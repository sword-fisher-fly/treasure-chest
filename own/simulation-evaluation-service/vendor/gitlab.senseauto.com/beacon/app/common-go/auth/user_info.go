package auth

import (
	"context"
	"encoding/json"
	"strings"

	cmerror "gitlab.senseauto.com/beacon/app/common-go/error"
	cmconstant "gitlab.senseauto.com/beacon/app/common-go/lib/constant"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	"google.golang.org/grpc"
	"google.golang.org/grpc/metadata"
)

type UserInfo struct {
	SessionID        uint64   `json:"session_id"`
	Platform         int32    `json:"platform"`
	LoginID          uint64   `json:"login_id"`
	OriginTenantID   uint64   `json:"origin_tenant_id"`
	TenantID         uint64   `json:"tenant_id"`
	OperateTenantIDs []uint64 `json:"operate_tenant_ids"`
	IsSystem         bool     `json:"is_system"`
	UserID           string   `json:"user_id"`
	GrantType        string   `json:"grant_type"`
}

func SetUserInfoHeader(ctx context.Context, userInfo *UserInfo) error {
	logger := cmlog.Extract(ctx)

	strUserInfo, err := json.Marshal(userInfo)
	if err != nil {
		return cmerror.InternalServerError.WithMessage(err.Error())
	}

	if err := grpc.SetHeader(ctx,
		metadata.Pairs(cmconstant.UserInfoHeader, string(strUserInfo)),
	); err != nil {
		return cmerror.InternalServerError.WithMessage(err.Error())
	}

	logger.Debug("set user info header")

	return nil
}

func ExtractUserInfoHeader(ctx context.Context) (*UserInfo, error) {
	md, ok := metadata.FromIncomingContext(ctx)
	if !ok {
		return nil, cmerror.BadRequest.WithMessage("empty metadata")
	}

	strUserInfos := md.Get(strings.ToLower(cmconstant.UserInfoHeader))
	if len(strUserInfos) == 0 {
		return nil, cmerror.BadRequest.WithMessage("empty user info")
	}

	var userInfo UserInfo
	if err := json.Unmarshal([]byte(strUserInfos[0]), &userInfo); err != nil {
		return nil, cmerror.BadRequest.WithError(err)
	}

	return &userInfo, nil
}

// UpgradeUserInfo 如果ctx中包含用户信息就直接设置IsSystem为true，如果不包含用户信息，就生成一个系统用户
func UpgradeUserInfo(ctx context.Context) (context.Context, error) {
	md, ok := metadata.FromIncomingContext(ctx)
	if !ok {
		md = metadata.MD{}
	}

	strUserInfos := md.Get(strings.ToLower(cmconstant.UserInfoHeader))
	if len(strUserInfos) == 0 || strUserInfos[0] == "" {
		strSysUserInfo, err := json.Marshal(createSystemUserInfo())
		if err != nil {
			return ctx, cmerror.InternalServerError.WithError(err)
		}

		strUserInfos = []string{string(strSysUserInfo)}
	}

	var userInfo UserInfo

	if err := json.Unmarshal([]byte(strUserInfos[0]), &userInfo); err != nil {
		return nil, cmerror.InternalServerError.WithError(err)
	}

	userInfo.IsSystem = true

	strUserInfo, err := json.Marshal(&userInfo)
	if err != nil {
		return nil, cmerror.InternalServerError.WithError(err)
	}

	md.Set(cmconstant.UserInfoHeader, string(strUserInfo))

	return metadata.NewOutgoingContext(ctx, md), nil
}

func createSystemUserInfo() *UserInfo {
	return &UserInfo{LoginID: 99, Platform: 1, IsSystem: true}
}
