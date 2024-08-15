package zookeeper

import (
	"fmt"
	"strings"
	"sync/atomic"
	"time"

	"github.com/go-zookeeper/zk"
)

var (
	defaultOldAIDCServers = []string{
		"10.165.61.1:32181",
		"10.165.61.1:32182",
		"10.165.61.1:32183",
	}

	defaultLocalHost = "127.0.0.1:2181"
)

// var defaultConnectCloudClient = NewClient(WithServers("127.0.0.1:2181"), WithCredential("admin", "WkQpVvGJhauaVjv"))

// var defaultMatrixCloudClient = NewClient(WithServers("localhost:2181"), WithCredential("admin", "EUcSFXsjddugbYP"))

// var defaultOldAIDCClient = NewClient(WithServers(defaultOldAIDCServers...), WithCredential("admin", "pcXPAsHdEGoGvLq"))

// var defaultLocalClient = NewClient(WithServers("127.0.0.1:2181"))

const (
	FlagPersistent int32 = 0
	FlagEphemeral  int32 = 1
	FlagSequence   int32 = 2
	FlagTTL        int32 = 4
)

type Client struct {
	config       Config
	conn         *zk.Conn
	acl          []zk.ACL
	evtCh        <-chan zk.Event
	eventCounter int64
}

func NewClient(opts ...Option) *Client {
	var config Config

	for _, opt := range opts {
		opt(&config)
	}

	if config.Timeout == 0 {
		config.Timeout = int64(defaultTimeout / time.Second)
	}

	fmt.Printf("Zk servers: %v\n", config.Servers)
	fmt.Printf("Zk config: %v\n", config)
	conn, evt, err := zk.Connect(config.Servers, time.Duration(config.Timeout)*time.Second)
	if err != nil {
		//panic(err)
		fmt.Printf("could not connect to zk, err: %v\n", err)
		return nil
	}

	acl := zk.WorldACL(zk.PermAll)

	if config.Credential.Username != "" || config.Credential.Password != "" {
		digest := fmt.Sprintf("%s:%s", config.Credential.Username, config.Credential.Password)

		if err := conn.AddAuth("digest", []byte(digest)); err != nil {
			// panic(err)
			fmt.Printf("could not add auth to zk, err: %v\n", err)
			return nil
		}

		acl = zk.DigestACL(zk.PermAll, config.Credential.Username, config.Credential.Password)
	}

	client := &Client{
		config: config,
		conn:   conn,
		acl:    acl,
		evtCh:  evt,
	}

	go client.processEvent()

	return client
}

func (c *Client) processEvent() {
	for ev := range c.evtCh {
		counter := atomic.AddInt64(&c.eventCounter, 1)
		fmt.Printf("%d -> Event(%s|%s): %v\n", counter, ev.Type, ev.State, ev)
		if ev.Type == zk.EventNotWatching && ev.State == zk.StateDisconnected {
			// fmt.Println("re-establish TCP connection with zookeeper cluster...")
			c.reconnect()
		}
	}

	fmt.Println("processEvent return")
}

func (c *Client) reconnect() {
	ticker := time.NewTicker(2 * time.Second)
	defer ticker.Stop()

	for range ticker.C {
		zkConn, ev, err := zk.Connect(c.config.Servers, time.Duration(c.config.Timeout)*time.Second)
		if err != nil {
			continue
		}

		fmt.Println("=========================================")
		fmt.Println("re-establish TCP connection with zk cluster")
		c.Close()
		c.conn = zkConn
		c.evtCh = ev

		go c.processEvent()

		break
	}
}

// Create, Get, Set, Exist, Delete, Children
/*
   nodeType:
	 FlagPersistent int32 = 0
	 FlagEphemeral  int32 = 1
	 FlagSequence   int32 = 2
	 FlagTTL        int32 = 4
*/
func (c *Client) Create(path string, data []byte, nodeType int32) (string, error) {
	return c.conn.Create(path, data, nodeType, c.acl)
}

func (c *Client) Exists(path string) (bool, error) {
	ok, _, err := c.conn.Exists(path)
	return ok, err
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

// ChildrenW returns the children of a znode and sets a watch.
// func (c *Conn) ChildrenW(path string) ([]string, *Stat, <-chan Event, error) {
func (c *Client) ChildrenW(path string) ([]string, error) {
	children, _, ch, err := c.conn.ChildrenW(path)
	go func() {
		for ev := range ch {
			fmt.Printf("@@@@  watch child event: %v  @@@@\n", ev)
		}
	}()

	return children, err
}

// RecursiveCreate 递归创建zk目录，已创建成功的目录不回滚，非原子操作
func (c *Client) RecursiveCreate(
	path string,
	data []byte,
	nodeType int32,
) (string, error) {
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
	}

	return path, nil
}

func (c *Client) Close() {
	c.conn.Close()
}
