package service

import (
	"context"
	"time"

	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
)

type _resourceRecycler struct {
	*_baseService
}

func newResourceRecycler(ctx context.Context) *_resourceRecycler {
	return &_resourceRecycler{
		_baseService: newBase(ctx),
	}
}

func (s *_resourceRecycler) run(ctx context.Context) {
	go s.cleanUpDeletedResourcesPeridically(ctx)
}

func (s *_resourceRecycler) cleanUpDeletedResourcesPeridically(ctx context.Context) {
	logger := cmlog.Extract(ctx)

	t := time.NewTicker(1 * time.Minute)
	defer t.Stop()

	logger.Infof("[recyler-worker] start ...")

	for {
		select {
		case <-ctx.Done():
			return
		case <-t.C:
		}
		// TODO: 分布式锁??
		caseResults, err := s.findDeletedCaseResults(ctx)
		if err != nil || len(caseResults) == 0 {
			continue
		}

		if err := s.releaseCaseResultResources(ctx, caseResults); err != nil {
			logger.Warnf("failed to release resources occupied by deleted case results: %v", err)
		}
	}
}
