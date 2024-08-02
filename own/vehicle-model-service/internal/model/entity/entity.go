package entity

type AdaptorParam struct {
	SimHost      string   `json:"sim_host" description:"sim_host"`
	TaskID       string   `json:"task_id"  description:"task id"`
	CaseID       string   `json:"case_id"  description:"case id"`
	ModelID      string   `json:"model_id" description:"model id"`
	ScenarioID   string   `json:"scenario_id" description:"scenario_id"`
	JobName      string   `json:"job_name" description:"job name"`
	JobNamespace string   `json:"job_namespace" description:"job namespace"`
	JobImage     string   `json:"job_image"     description:"job image"`
	JobCommand   []string `json:"job_command"   description:"job command"`
	JobArgs      []string `json:"job_args"      description:"job arguments"`
	JobEnvs      []string `json:"job_envs" description:"job envs"`
}
