package service

import (
	"encoding/json"
	"fmt"
	"strconv"
	"strings"

	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/lib/constant"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/model/dao"
	batchv1 "k8s.io/api/batch/v1"
	corev1 "k8s.io/api/core/v1"
	v1 "k8s.io/apimachinery/pkg/apis/meta/v1"
	intstr "k8s.io/apimachinery/pkg/util/intstr"
)

type ContainerParam struct {
	Name    string
	Image   string
	Command []string
	Args    []string
	Envs    []string
}

type JobParam struct {
	ID           uint64 // correlation with id in the table `simulation_case_result`
	Name         string
	Namespace    string
	TaskID       uint64
	CaseID       uint64
	ModelID      uint64
	NodeSelector map[string]string
	Containers   []*ContainerParam
}

type ServiceParam struct {
	ID        uint64 // the same as job ID as the selector field in Pod
	Name      string
	Namespace string
	Port      int32
}

type Case struct {
	CaseID     string `json:"case_id"`
	CaseS3Path string `json:"case_s3_path"`
	HMIS3Path  string `json:"hmi_s3_path"`
}

// Reference: https://github.com/alexellis/run-job/blob/master/main.go
//
//nolint:funlen
func (p JobParam) build() *batchv1.Job {
	containers := make([]corev1.Container, 0, len(p.Containers))

	var (
		parallel              int32 = 1
		backOffLimit          int32 = 1
		defaultVolumeName           = "sim-log"
		defaultVolumePath           = "/tmp"
		defaultServiceAccount       = "simulation-evaluation-service"
	)

	minioAccessKeyEnv := corev1.EnvVar{
		Name: "MINIO_ACCESS_KEY",
		ValueFrom: &corev1.EnvVarSource{
			SecretKeyRef: &corev1.SecretKeySelector{
				Key: "minio_admin_access_key",
				LocalObjectReference: corev1.LocalObjectReference{
					Name: "password-secrets",
				},
			},
		},
	}

	minioSecretKeyEnv := corev1.EnvVar{
		Name: "MINIO_SECRET_KEY",
		ValueFrom: &corev1.EnvVarSource{
			SecretKeyRef: &corev1.SecretKeySelector{
				Key: "minio_admin_secret_key",
				LocalObjectReference: corev1.LocalObjectReference{
					Name: "password-secrets",
				},
			},
		},
	}

	minioEndpointEnv := corev1.EnvVar{
		Name:  "MINIO_ENDPOINT",
		Value: "minio-default.component.svc.cluster.local:9000",
	}

	for _, c := range p.Containers {
		envVars := make([]corev1.EnvVar, 0, len(c.Envs)+3)

		for _, e := range c.Envs {
			fields := strings.SplitN(e, "=", 2)
			envVars = append(envVars, corev1.EnvVar{
				Name:  strings.ToUpper(fields[0]),
				Value: fields[1],
			})
		}

		envVars = append(envVars, minioEndpointEnv, minioAccessKeyEnv, minioSecretKeyEnv)

		containers = append(containers, corev1.Container{
			Name:            c.Name,
			Image:           c.Image,
			Command:         c.Command,
			Args:            c.Args,
			Env:             envVars,
			ImagePullPolicy: corev1.PullAlways,
			VolumeMounts: []corev1.VolumeMount{
				{
					Name:      defaultVolumeName,
					MountPath: defaultVolumePath,
				},
			},
		})
	}

	return &batchv1.Job{
		ObjectMeta: v1.ObjectMeta{
			Name:      p.Name,
			Namespace: p.Namespace,
			Labels: map[string]string{
				"run": buildJobLabel(p.ID),
			},
		},
		Spec: batchv1.JobSpec{
			Parallelism: &parallel,
			Template: corev1.PodTemplateSpec{
				ObjectMeta: v1.ObjectMeta{
					Labels: map[string]string{
						"run": buildJobLabel(p.ID),
					},
				},
				Spec: corev1.PodSpec{
					NodeSelector: p.NodeSelector,
					ImagePullSecrets: []corev1.LocalObjectReference{
						{Name: "inner"},
					},
					ServiceAccountName: defaultServiceAccount,
					Containers:         containers,
					RestartPolicy:      corev1.RestartPolicyNever,
					Volumes: []corev1.Volume{
						{
							Name: defaultVolumeName,
							VolumeSource: corev1.VolumeSource{
								EmptyDir: &corev1.EmptyDirVolumeSource{},
							},
						},
					},
				},
			},
			BackoffLimit:            &backOffLimit,
			TTLSecondsAfterFinished: &constant.DefaultJobTTL,
		},
	}
}

func (s ServiceParam) build() *corev1.Service {
	return &corev1.Service{
		ObjectMeta: v1.ObjectMeta{
			Name:      s.Name,
			Namespace: s.Namespace,
		},
		Spec: corev1.ServiceSpec{
			Ports: []corev1.ServicePort{
				{
					Name:     "web",
					Protocol: "TCP",
					Port:     s.Port,
					TargetPort: intstr.IntOrString{
						IntVal: s.Port,
					},
				},
			},
			Selector: map[string]string{
				"run": buildJobLabel(s.ID),
			},
			Type: corev1.ServiceTypeClusterIP,
		},
	}
}

func buildJobLabel(id uint64) string {
	return buildJobName(id)
}

func buildJobName(id uint64) string {
	return fmt.Sprintf("engine-job-%d", id)
}

// TODO:
// Deprecated: in order to be compatible with the mvp0.3 images.
//
//nolint:unused
func (s *_simulationEngineJobManager) convertCaseParamToJobParam(c *dao.CaseResult) *JobParam {
	const (
		defaultEngineWSName  = "engine-ws"
		defaultEngineName    = "sim-engine"
		defaultEngineWsImage = "registry.sensetime.com/beacon/simeval/engine-ws:latest"
		defaultEngineImage   = "registry.sensetime.com/beacon/simeval/simulation:latest"

		defaultGRPCAddress = "localhost:34567"

		// TODO: the fileName is too simple to identify the different case and it should be replaced by the real case name.
		defaultCasePath   = "/tmp/sim/case.zip"
		defaultLogPath    = "/tmp/sim/log.txt"
		defaultHMIPath    = "/tmp/sim/hmi.zip"
		defaultResultPath = "/tmp/sim/result.txt"
	)

	filePrefix := getCaseNameFromCasePath(c.CasePath)

	hmiS3Path := buildHMIS3Path(c.TaskID, c.CaseID, filePrefix)
	logS3Path := buildLogS3Path(c.TaskID, c.CaseID, filePrefix)

	return &JobParam{
		ID:           c.ID, // called as `scenario_id`, referencing the `id` field in the table `simulation_case_result`
		Name:         buildJobName(c.ID),
		Namespace:    constant.DefaultNamespace,
		TaskID:       c.TaskID,
		CaseID:       c.CaseID,
		ModelID:      c.ModelID,
		NodeSelector: s.jobNodeSelector,
		Containers: []*ContainerParam{
			{
				Name:  defaultEngineWSName,
				Image: defaultEngineWsImage,
				Envs: []string{
					fmt.Sprintf("GRPC_ADDRESS=%s", defaultGRPCAddress),
					fmt.Sprintf("CASE_S3_PATH=%s", c.CasePath),
					fmt.Sprintf("HMI_S3_PATH=%s", hmiS3Path),
					fmt.Sprintf("LOG_S3_PATH=%s", logS3Path),
					fmt.Sprintf("CASE_PATH=%s", defaultCasePath),
					fmt.Sprintf("LOG_PATH=%s", defaultLogPath),
					fmt.Sprintf("HMI_PATH=%s", defaultHMIPath),
					fmt.Sprintf("RESULT_PATH=%s", defaultResultPath),
					fmt.Sprintf("TASK_ID=%d", c.TaskID),
					fmt.Sprintf("CASE_ID=%d", c.CaseID),
				},
			},
			{
				Name:    defaultEngineName,
				Image:   defaultEngineImage,
				Command: []string{"bash"},
				Args:    []string{"start.sh"},
				Envs: []string{
					fmt.Sprintf("CASE_PATH=%s", defaultCasePath),
					fmt.Sprintf("LOG_PATH=%s", defaultLogPath),
					fmt.Sprintf("HMI_PATH=%s", defaultHMIPath),
					fmt.Sprintf("RESULT_PATH=%s", defaultResultPath),
				},
			},
		},
	}
}

func convertScenarioCaseParamToJobParam(
	imagePath string,
	nodeSelector map[string]string,
	taskStyle string,
	c *dao.CaseResult,
) *JobParam {
	filePrefix := getCaseNameFromCasePath(c.CasePath)

	hmiS3Path := buildHMIS3Path(c.TaskID, c.CaseID, filePrefix)
	logS3Path := buildLogS3Path(c.TaskID, c.CaseID, filePrefix)

	cases := []*Case{
		{
			CaseID:     strconv.FormatUint(c.ID, 10),
			CaseS3Path: c.CasePath,
			HMIS3Path:  hmiS3Path,
		},
	}

	caseList, _ := json.Marshal(cases)

	return &JobParam{
		ID:           c.ID, // called as `scenario_id`, referencing the `id` field in the table `simulation_case_result`
		Name:         buildJobName(c.ID),
		Namespace:    constant.DefaultNamespace,
		TaskID:       c.TaskID,
		CaseID:       c.CaseID,
		ModelID:      c.ModelID,
		NodeSelector: nodeSelector,
		Containers: []*ContainerParam{
			{
				Name:  defaultEngineWrapperName,
				Image: imagePath,
				Envs: []string{
					fmt.Sprintf("GRPC_ADDRESS=%s", defaultGRPCAddress),
					fmt.Sprintf("TASK_TYPE=%s", TaskTypeScenarioTest),
					fmt.Sprintf("CASE_LIST=%s", string(caseList)),
					fmt.Sprintf("AGENT_STYLE=%s", taskStyle),
					fmt.Sprintf("LOG_S3_PATH=%s", logS3Path),
					fmt.Sprintf("TASK_ID=%d", c.TaskID),
				},
			},
		},
	}
}

// Build an image with `engine` base image. Combine the main image and the side car image into one image which makes the job more stable and simple.
func convertRoadCasesParamToJobParam(
	imagePath string,
	nodeSelector map[string]string,
	taskStyle string,
	cs []*dao.CaseResult,
) *JobParam {
	taskID, modelID := cs[0].TaskID, cs[0].ModelID
	cases := make([]*Case, 0, len(cs))

	for _, c := range cs {
		filePrefix := getCaseNameFromCasePath(c.CasePath)
		hmiS3Path := buildHMIS3Path(c.TaskID, c.CaseID, filePrefix)

		cases = append(cases, &Case{
			CaseID:     strconv.FormatUint(c.ID, 10),
			CaseS3Path: c.CasePath,
			HMIS3Path:  hmiS3Path,
		})
	}

	logPath := buildRoadSimLogS3Path(taskID)
	caseList, _ := json.Marshal(cases)

	return &JobParam{
		ID:           taskID,
		Name:         buildJobName(taskID),
		Namespace:    constant.DefaultNamespace,
		TaskID:       taskID,
		ModelID:      modelID,
		NodeSelector: nodeSelector,
		Containers: []*ContainerParam{
			{
				Name:  defaultEngineWrapperName,
				Image: imagePath,
				Envs: []string{
					fmt.Sprintf("GRPC_ADDRESS=%s", defaultGRPCAddress),
					fmt.Sprintf("TASK_TYPE=%s", TaskTypeRoadTest),
					fmt.Sprintf("CASE_LIST=%s", string(caseList)),
					fmt.Sprintf("AGENT_STYLE=%s", taskStyle),
					fmt.Sprintf("LOG_S3_PATH=%s", logPath),
					fmt.Sprintf("TASK_ID=%d", taskID),
				},
			},
		},
	}
}
