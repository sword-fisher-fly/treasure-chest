package minio

type BucketOptions struct {
	region     string
	policy     string
	autoCreate bool
}

func (o BucketOptions) GetRegion() string {
	return o.region
}

func (o BucketOptions) GetPolicy() string {
	return o.policy
}

func (o BucketOptions) GetAutoCreate() bool {
	return o.autoCreate
}

type OptionSetter func(*BucketOptions)

type _setterWrapper struct{}

var Option = _setterWrapper{}

func (w _setterWrapper) WithRegion(location string) OptionSetter {
	return func(o *BucketOptions) {
		o.region = location
	}
}

func (w _setterWrapper) WithPolicy(policy string) OptionSetter {
	return func(o *BucketOptions) {
		o.policy = policy
	}
}

func (w _setterWrapper) WithAutoCreate(autoCreate bool) OptionSetter {
	return func(o *BucketOptions) {
		o.autoCreate = autoCreate
	}
}

func EvaluateOpts(setters []OptionSetter) BucketOptions {
	opts := BucketOptions{
		region:     "",
		policy:     "",
		autoCreate: false,
	}

	for _, setter := range setters {
		setter(&opts)
	}

	return opts
}
