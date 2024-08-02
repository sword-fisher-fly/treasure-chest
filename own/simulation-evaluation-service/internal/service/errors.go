package service

import "errors"

var (
	errDuplicateName      = errors.New("名称重复")
	errSyncingCase        = errors.New("正在同步case数据,请稍后更新")
	errCaseGroupIDsFormat = errors.New("场景集IDs格式不对")
	errLogPathEmpty       = errors.New("log文件路径为空")
	// errHmiPathEmpty       = errors.New("hmi文件路径为空")
	errEmptyCaseGroupIDs = errors.New("case_group_ids为空")
	errEmptyCaseIDs      = errors.New("case_ids为空")
)
