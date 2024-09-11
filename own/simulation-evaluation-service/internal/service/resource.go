package service

import (
	"fmt"
	"strings"

	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/lib/constant"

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
