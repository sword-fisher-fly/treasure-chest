package elastic_utils

import "fmt"

func (r *SearchResult) For(f func(i int, hit *SearchHit) error) error {
	if r == nil {
		return fmt.Errorf("search response is nil")
	}

	if r.Hits == nil || r.Hits.Hits == nil || len(r.Hits.Hits) == 0 {
		return nil
	}

	for i, hit := range r.Hits.Hits {
		if err := f(i, hit); err != nil {
			return err
		}
	}

	return nil
}

func (r *SearchResult) HitsCount() int {
	if r == nil || r.Hits == nil {
		return 0
	}

	return len(r.Hits.Hits)
}
