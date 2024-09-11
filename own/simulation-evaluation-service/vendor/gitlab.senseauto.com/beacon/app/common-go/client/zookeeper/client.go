package zookeeper

import (
	"context"
	"fmt"
	"strings"
	"time"

	"github.com/go-zookeeper/zk"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
)

const (
	FlagPersistent int32 = 0
	FlagEphemeral  int32 = 1
	FlagSequence   int32 = 2
	FlagTTL        int32 = 4
)

type Client struct {
	conn  *zk.Conn
	acl   []zk.ACL
	evtCh <-chan zk.Event
}

func NewClient(ctx context.Context, cfg Config) *Client {
	logger := cmlog.Extract(ctx)

	timeout := time.Duration(cfg.Timeout) * time.Second

	conn, evt, err := zk.Connect(cfg.Servers, timeout)
	if err != nil {
		logger.Panic(err)
	}

	acl := zk.WorldACL(zk.PermAll)

	if cfg.Username != "" || cfg.Password != "" {
		if err := conn.AddAuth("digest", []byte(fmt.Sprintf("%s:%s", cfg.Username, cfg.Password))); err != nil {
			logger.Panic(err)
		}

		acl = zk.DigestACL(zk.PermAll, cfg.Username, cfg.Password)
	}

	client := &Client{
		conn:  conn,
		acl:   acl,
		evtCh: evt,
	}

	go client.processEvent(ctx)

	return client
}

func (c *Client) processEvent(ctx context.Context) {
	logger := cmlog.Extract(ctx)

	defer func() {
		logger.Debug("zk process event closing")
	}()

	for evt := range c.evtCh {
		fmt.Println(evt)
	}
}

func (c *Client) Create(path string, data []byte, nodeType int32) (string, error) {
	return c.conn.Create(path, data, nodeType, c.acl)
}

// RecursiveCreate 递归创建zk目录，已创建成功的目录不回滚，非原子操作
func (c *Client) RecursiveCreate(
	ctx context.Context,
	path string,
	data []byte,
	nodeType int32,
) (string, error) {
	logger := cmlog.Extract(ctx)

	isExists, err := c.Exists(path)
	if err != nil {
		return "", err
	}

	if isExists {
		return path, nil
	}

	routes := strings.Split(strings.TrimSuffix(strings.TrimPrefix(path, "/"), "/"), "/")

	newPath := ""
	needCheck := true

	for _, route := range routes {
		newPath = strings.Join([]string{newPath, route}, "/")

		if needCheck {
			isExists, err := c.Exists(newPath)
			if err != nil {
				return "", err
			}

			// 如果存在，下一级也要检查，如果不存在，下一级就直接创建不用检查了
			needCheck = isExists

			if isExists {
				continue
			}
		}

		if _, err := c.Create(newPath, data, nodeType); err != nil {
			if err != zk.ErrNodeExists {
				return "", err
			}
		}

		logger.Debugf("create zk node %s success", path)
	}

	return path, nil
}

func (c *Client) Exists(path string) (bool, error) {
	isExists, _, err := c.conn.Exists(path)
	return isExists, err
}

func (c *Client) Get(path string) ([]byte, error) {
	data, _, err := c.conn.Get(path)
	return data, err
}

func (c *Client) Delete(path string) error {
	_, stat, err := c.conn.Get(path)
	if err != nil {
		return err
	}

	err = c.conn.Delete(path, stat.Version)

	return err
}

func (c *Client) Set(path string, data []byte) error {
	_, state, err := c.conn.Get(path)
	if err != nil {
		return err
	}

	if state == nil {
		return fmt.Errorf("path %v zk stat is nil", path)
	}

	_, err = c.conn.Set(path, data, state.Version)

	return err
}

func (c *Client) Children(path string) ([]string, error) {
	children, _, err := c.conn.Children(path)
	return children, err
}

func (c *Client) Close() {
	c.conn.Close()
}
