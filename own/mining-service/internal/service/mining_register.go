package service

import (
	"context"
	"fmt"
	"os"
	"strings"
	"time"

	cmclient "gitlab.senseauto.com/beacon/app/common-go/client"
	cmzk "gitlab.senseauto.com/beacon/app/common-go/client/zookeeper"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	"gitlab.senseauto.com/beacon/app/mining-service/internal/lib/constant"
)

func (s *MiningServer) setupMiningInstanceRegister(ctx context.Context) error {
	logger := cmlog.Extract(ctx)

	if _, err := s.zkClient.RecursiveCreate(ctx, constant.MiningInstanceZkPathPrefix, nil, cmzk.FlagPersistent); err != nil {
		logger.Panicf("failed to create zk prefix, err: %v", err)

		return err
	}

	nodePath := fmt.Sprintf("%s/%s", constant.MiningInstanceZkPathPrefix, os.Getenv(constant.EnvPodIP))

	if _, err := s.zkClient.Create(nodePath, nil, cmzk.FlagEphemeral); err != nil {
		return err
	}

	ticker := time.NewTicker(constant.ZkReconnectInterval)
	defer ticker.Stop()

	go func() {
		for {
			select {
			case <-ctx.Done():
				return
			case <-ticker.C:
				if _, err := s.zkClient.Create(nodePath, nil, cmzk.FlagEphemeral); err != nil {
					if !strings.Contains(err.Error(), "node already exists") {
						logger.Errorf("failed to register podIP: %s as an ephemeral node of the zookeeper, err: %v", os.Getenv(constant.EnvPodIP), err)
					} else {
						// TODO: recreate a zk client and establish a new connection to zookeeper
						s.zkClient.Close()
						s.zkClient = cmclient.Zookeeper.New(ctx)
					}
				}
			}
		}
	}()

	return nil
}

func (s *MiningServer) getAllActiveMiningInstance(ctx context.Context) ([]string, error) {
	return s.zkClient.Children(constant.MiningInstanceZkPathPrefix)
}
