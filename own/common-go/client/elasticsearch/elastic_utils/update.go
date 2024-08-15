// Copyright 2012-present Oliver Eilhard. All rights reserved.
// Use of this source code is governed by a MIT-license.
// See http://olivere.mit-license.org/license.txt for details.

package elastic_utils

import "encoding/json"

// UpdateBody updates a document in Elasticsearch.
// See https://www.elastic.co/guide/en/elasticsearch/reference/6.8/docs-update.html
// for details.
type UpdateBody struct {
	script         *Script
	fsc            *FetchSourceContext
	upsert         interface{}
	scriptedUpsert *bool
	docAsUpsert    *bool
	detectNoop     *bool
	doc            interface{}
}

// NewUpdateBody creates the update body.
func NewUpdateBody() *UpdateBody {
	return &UpdateBody{}
}

// Doc allows for updating a partial document.
func (s *UpdateBody) Doc(doc interface{}) *UpdateBody {
	s.doc = doc
	return s
}

// Upsert can be used to index the document when it doesn't exist yet.
// Use this e.g. to initialize a document with a default value.
func (s *UpdateBody) Upsert(doc interface{}) *UpdateBody {
	s.upsert = doc
	return s
}

// DocAsUpsert can be used to insert the document if it doesn't already exist.
func (s *UpdateBody) DocAsUpsert(docAsUpsert bool) *UpdateBody {
	s.docAsUpsert = &docAsUpsert
	return s
}

// DetectNoop will instruct Elasticsearch to check if changes will occur
// when updating via Doc. It there aren't any changes, the request will
// turn into a no-op.
func (s *UpdateBody) DetectNoop(detectNoop bool) *UpdateBody {
	s.detectNoop = &detectNoop
	return s
}

// ScriptedUpsert should be set to true if the referenced script
// (defined in Script or ScriptId) should be called to perform an insert.
// The default is false.
func (s *UpdateBody) ScriptedUpsert(scriptedUpsert bool) *UpdateBody {
	s.scriptedUpsert = &scriptedUpsert
	return s
}

// FetchSource asks Elasticsearch to return the updated _source in the response.
func (s *UpdateBody) FetchSource(fetchSource bool) *UpdateBody {
	if s.fsc == nil {
		s.fsc = NewFetchSourceContext(fetchSource)
	} else {
		s.fsc.SetFetchSource(fetchSource)
	}
	return s
}

// FetchSourceContext indicates that _source should be returned in the response,
// allowing wildcard patterns to be defined via FetchSourceContext.
func (s *UpdateBody) FetchSourceContext(fetchSourceContext *FetchSourceContext) *UpdateBody {
	s.fsc = fetchSourceContext
	return s
}

// Build returns the body part of the document request.
func (s *UpdateBody) Build() (interface{}, error) {
	source := make(map[string]interface{})

	if s.script != nil {
		src, err := s.script.Source()
		if err != nil {
			return nil, err
		}
		source["script"] = src
	}

	if s.scriptedUpsert != nil {
		source["scripted_upsert"] = *s.scriptedUpsert
	}

	if s.upsert != nil {
		source["upsert"] = s.upsert
	}

	if s.doc != nil {
		source["doc"] = s.doc
	}
	if s.docAsUpsert != nil {
		source["doc_as_upsert"] = *s.docAsUpsert
	}
	if s.detectNoop != nil {
		source["detect_noop"] = *s.detectNoop
	}
	if s.fsc != nil {
		src, err := s.fsc.Source()
		if err != nil {
			return nil, err
		}
		source["_source"] = src
	}

	return source, nil
}

// UpdateResponse is the result of updating a document in Elasticsearch.
type UpdateResponse struct {
	Index         string      `json:"_index,omitempty"`
	Type          string      `json:"_type,omitempty"`
	Id            string      `json:"_id,omitempty"`
	Version       int64       `json:"_version,omitempty"`
	Result        string      `json:"result,omitempty"`
	Shards        *ShardsInfo `json:"_shards,omitempty"`
	SeqNo         int64       `json:"_seq_no,omitempty"`
	PrimaryTerm   int64       `json:"_primary_term,omitempty"`
	Status        int         `json:"status,omitempty"`
	ForcedRefresh bool        `json:"forced_refresh,omitempty"`
	GetResult     *GetResult  `json:"get,omitempty"`
}

// GetResult is the outcome of GetService.Do.
type GetResult struct {
	Index       string                 `json:"_index"`   // index meta field
	Type        string                 `json:"_type"`    // type meta field
	Id          string                 `json:"_id"`      // id meta field
	Uid         string                 `json:"_uid"`     // uid meta field (see MapperService.java for all meta fields)
	Routing     string                 `json:"_routing"` // routing meta field
	Parent      string                 `json:"_parent"`  // parent meta field
	Version     *int64                 `json:"_version"` // version number, when Version is set to true in SearchService
	SeqNo       *int64                 `json:"_seq_no"`
	PrimaryTerm *int64                 `json:"_primary_term"`
	Source      *json.RawMessage       `json:"_source,omitempty"`
	Found       bool                   `json:"found,omitempty"`
	Fields      map[string]interface{} `json:"fields,omitempty"`
	//Error     string                 `json:"error,omitempty"` // used only in MultiGet
	// TODO double-check that MultiGet now returns details error information
	Error *ErrorDetails `json:"error,omitempty"` // only used in MultiGet
}
