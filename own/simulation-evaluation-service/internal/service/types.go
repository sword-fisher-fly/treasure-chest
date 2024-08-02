package service

// 1. 道路测试  2. 场景测试
type TaskType int32

const (
	TaskTypeUnknown TaskType = iota
	TaskTypeRoadTest
	TaskTypeScenarioTest
)

// 旧的: 0. ALL 1. 初始化 2. 执行中 3. 已完成 4. 暂停中
// 新的: 0. ALL 1. 初始化 2. 生成case 3. 等待评测 4. 运行中 5. 已完成 6. 已终止

type TaskStatus int32

// const (
// 	TaskAll TaskStatus = iota
// 	TaskInit
// 	TaskRunning
// 	TaskFinished
// 	TaskPaused // TERMINATED
// )

const (
	TaskAll TaskStatus = iota
	TaskInit
	TaskCaseGenerating
	TaskEvalWaiting
	TaskRunning
	TaskFinished
	TaskPaused // TERMINATED
	TaskCaseGenerationFailed
)

// 仿真case结果状态 0. 未开始(N/A) 1. 开始(N/A) 2. 通过 3. 未通过
type CaseStatus int32

const (
	CaseNotStarted CaseStatus = iota
	CaseStarted
	CasePass
	CaseNotPass
	CaseUnknown
)

type JobStatus int32

const (
	JobDeleted     JobStatus = -1
	JobNotStarted  JobStatus = 0
	JobRunning     JobStatus = 1
	JobSuccess     JobStatus = 2
	JobFail        JobStatus = 3
	JobTerminated  JobStatus = 4
	JobLaunchFaild JobStatus = 5
	JobExpired     JobStatus = 6
)

type CaseGenJobStatus int32

const (
	CaseGenJobNotStarted CaseGenJobStatus = iota
	CaseGenJobRunning
	CaseGenJobSuccess
	CaseGenJobFail
	CaseGenJobTerminated
)

type ApprovalStatus int32

const (
	UnApproved ApprovalStatus = iota
	ApprovalPass
	ApprovalNotPass
)

type TaskStyle int32

const (
	TaskStyleClose TaskStyle = iota
	TaskStyleBalance
	TaskStyleConsertive
	TaskStyleRadical
)

func (t TaskType) String() string {
	switch t {
	case TaskTypeRoadTest:
		return "road"
	case TaskTypeScenarioTest:
		return "scenario"
	default:
		return "unknown"
	}
}
