package elasticsearch

import (
	"bytes"
	"context"
	"encoding/json"
	"errors"
	"io"
	"time"

	"github.com/elastic/go-elasticsearch/v6"
	"github.com/elastic/go-elasticsearch/v6/esapi"
	"github.com/elastic/go-elasticsearch/v6/esutil"
	esutils "gitlab.senseauto.com/beacon/app/common-go/client/elasticsearch/elastic_utils"
)

type Wrapper struct {
	*elasticsearch.Client
}

func New(ctx context.Context, cfg Config) *Wrapper {
	return &Wrapper{
		Client: NewClient(ctx, cfg),
	}
}

func (c *Wrapper) Global(ctx context.Context, cfg Config) {
	// 确保receiver的引用内容变更
	*c = *New(ctx, cfg)
}

func (c *Wrapper) CatIndices(ctx context.Context, indices ...string) (*esutils.CatIndicesResponse, error) {
	if len(indices) == 0 {
		return nil, errors.New("search index empty")
	}

	res, err := c.Cat.Indices(
		c.Cat.Indices.WithContext(ctx),
		c.Cat.Indices.WithIndex(indices...),
		c.Cat.Indices.WithFormat("json"),
		c.Cat.Indices.WithBytes("b"),
	)
	if err != nil {
		return nil, err
	}

	defer res.Body.Close()

	if res.StatusCode == 404 {
		return nil, errors.New("index not found")
	}

	response := new(esutils.CatIndicesResponse)
	if err := json.NewDecoder(res.Body).Decode(response); err != nil {
		return nil, err
	}

	return response, nil
}

type EsSearchRequest struct {
	Query       interface{}
	QueryString string
	Indices     []string
	Offset      int
	Limit       int
	ScrollID    string
	Scroll      time.Duration
}

func (c *Wrapper) Query(ctx context.Context, request EsSearchRequest) (*esutils.SearchResult, error) {
	if len(request.Indices) == 0 {
		return nil, errors.New("search index empty")
	}

	var body io.Reader

	if request.QueryString != "" {
		body = bytes.NewReader([]byte(request.QueryString))
	} else {
		body = esutil.NewJSONReader(request.Query)
	}

	res, err := c.Search(
		c.Search.WithContext(ctx),
		c.Search.WithIndex(request.Indices...),
		c.Search.WithBody(body),
		c.Search.WithFrom(request.Offset),
		c.Search.WithSize(request.Limit),
		c.Search.WithIgnoreUnavailable(true), // 忽略节点失败和index不存在错误
	)
	if err != nil {
		return nil, err
	}

	defer res.Body.Close()

	response := new(esutils.SearchResult)
	if err := json.NewDecoder(res.Body).Decode(response); err != nil {
		return nil, err
	}

	return response, nil
}

func (c *Wrapper) DoScroll(ctx context.Context, request EsSearchRequest) (*esutils.SearchResult, error) {
	if len(request.Indices) == 0 {
		return nil, errors.New("search index empty")
	}

	var body io.Reader

	if request.QueryString != "" {
		body = bytes.NewReader([]byte(request.QueryString))
	} else {
		body = esutil.NewJSONReader(request.Query)
	}

	if request.Scroll == 0 {
		request.Scroll = 5 * time.Minute
	}

	var (
		err error
		res *esapi.Response
	)

	if request.ScrollID == "" {
		if res, err = c.Search(
			c.Search.WithContext(ctx),
			c.Search.WithIndex(request.Indices...),
			c.Search.WithBody(body),
			c.Search.WithScroll(request.Scroll),
			c.Search.WithSize(request.Limit),
			c.Search.WithIgnoreUnavailable(true), // 忽略节点失败和index不存在错误
		); err != nil {
			return nil, err
		}
	} else {
		if res, err = c.Scroll(
			c.Scroll.WithContext(ctx),
			c.Scroll.WithScroll(request.Scroll),
			c.Scroll.WithScrollID(request.ScrollID),
		); err != nil {
			return nil, err
		}
	}

	defer res.Body.Close()

	response := new(esutils.SearchResult)
	if err := json.NewDecoder(res.Body).Decode(response); err != nil {
		return nil, err
	}

	return response, nil
}
