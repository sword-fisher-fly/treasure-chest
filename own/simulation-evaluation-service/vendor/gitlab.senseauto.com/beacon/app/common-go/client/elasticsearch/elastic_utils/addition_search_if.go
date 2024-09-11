package elastic_utils

func IfTermQuery(use bool, name string, value interface{}) *TermQuery {
	if !use {
		return nil
	}

	return NewTermQuery(name, value)
}

func IfTermsQuery(use bool, name string, value ...interface{}) *TermsQuery {
	if !use {
		return nil
	}

	return NewTermsQuery(name, value...)
}

func IfRangeQuery(use bool, rangeQuery *RangeQuery) *RangeQuery {
	if !use {
		return nil
	}

	return rangeQuery
}

func IfWildcardQuery(use bool, name, wildcard string) *WildcardQuery {
	if !use {
		return nil
	}

	return NewWildcardQuery(name, wildcard)
}
