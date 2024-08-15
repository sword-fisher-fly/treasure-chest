package kafka

type readerOptions struct {
	offset     *int64
	groupID    *string
	autoCommit *bool
}

type ReaderOption func(cfg *readerOptions) *readerOptions

func WithStartOffset(v int64) ReaderOption {
	return func(opt *readerOptions) *readerOptions {
		opt.offset = &v
		return opt
	}
}

func WithGroup(v string) ReaderOption {
	return func(opt *readerOptions) *readerOptions {
		opt.groupID = &v
		return opt
	}
}

func WithAutoCommitEnabled(v bool) ReaderOption {
	return func(opt *readerOptions) *readerOptions {
		opt.autoCommit = &v
		return opt
	}
}
