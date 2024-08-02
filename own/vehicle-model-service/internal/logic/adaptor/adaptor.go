package adaptor

import (
	"context"
	"errors"
	"fmt"
	"os"
	"strings"
	"time"

	"github.com/gogf/gf/v2/frame/g"
	"github.com/gogf/gf/v2/os/gctx"
	"gitlab.senseauto.com/beacon/app/vehicle-model-service/internal/consts"
	"gitlab.senseauto.com/beacon/app/vehicle-model-service/internal/k8s"
	"gitlab.senseauto.com/beacon/app/vehicle-model-service/internal/model/entity"
	"gitlab.senseauto.com/beacon/app/vehicle-model-service/internal/service"
	batchv1 "k8s.io/api/batch/v1"
	corev1 "k8s.io/api/core/v1"
	v1 "k8s.io/apimachinery/pkg/apis/meta/v1"
	"k8s.io/apimachinery/pkg/watch"
	"k8s.io/client-go/tools/cache"
	toolsWatch "k8s.io/client-go/tools/watch"
	"sigs.k8s.io/yaml"
)

type sAdaptor struct {
	jobCh chan *batchv1.Job

	podIP    string
	hostName string

	nfsServer         string
	nfsPath           string
	adaptorMap        map[string]string
	defaultModelImage string

	c *k8s.K8SClient
}

func init() {
	service.RegisterAdaptor(New())
}

func New() service.IAdaptor {
	ctx := gctx.New()

	c, err := k8s.NewK8SClient(ctx)
	if err != nil {
		g.Log().Line().Panicf(ctx, "failed to create k8s client, err: %v", err)
		return nil
	}

	adaptorMap := g.Cfg().MustGet(ctx, "adaptor_map").MapStrStr()
	nfsServer := g.Cfg().MustGet(ctx, "nfs_server").String()
	nfsPath := g.Cfg().MustGet(ctx, "nfs_path").String()
	defaultModelImage := g.Cfg().MustGet(ctx, "default_model_image").String()

	g.Log().Line().Infof(ctx, "adaptor map: %v", adaptorMap)
	g.Log().Line().Infof(ctx, "nfs server: %v", nfsServer)

	sa := &sAdaptor{
		jobCh:             make(chan *batchv1.Job, consts.MaxJobChanSize),
		podIP:             os.Getenv(consts.EnvPodIP),
		hostName:          os.Getenv(consts.HostName),
		nfsServer:         nfsServer,
		nfsPath:           nfsPath,
		adaptorMap:        adaptorMap,
		defaultModelImage: defaultModelImage,
		c:                 c,
	}

	go sa.run(ctx)

	return sa
}

func (s *sAdaptor) StartAdaptor(ctx context.Context, p *entity.AdaptorParam) error {
	const (
		defaultNamespace = "app"
	)

	if p == nil {
		return errors.New("illegal request parameter, adaptor param pointer is nil")
	}

	p.JobEnvs = s.buildJobEnvs(p)
	p.JobName = s.buildJobName(p)
	p.JobNamespace = defaultNamespace

	v, ok := s.adaptorMap[p.ModelID]
	if !ok {
		g.Log().Line().Warningf(ctx, "the image for model:%s has not been found", p.ModelID)
	}

	if v == "" {
		v = s.defaultModelImage
	}

	p.JobImage = v
	p.JobCommand = nil

	job := s.buildJobSpec(p)

	jobData, _ := yaml.Marshal(job)

	g.Log().Line().Infof(ctx, "create job:\n%v", string(jobData))

	respJob, err := s.c.CreateJob(ctx, job.Namespace, job)
	if err != nil {
		return err
	}

	s.jobCh <- respJob

	return nil
}

func (s *sAdaptor) StopAdaptor(ctx context.Context, p *entity.AdaptorParam) error {
	return s.c.DeleteJob(ctx, p.JobNamespace, p.JobName)
}

// /////////////////////////////////////////////////
//
//	Internal Methods
//
// /////////////////////////////////////////////////

func (s *sAdaptor) run(ctx context.Context) {
	t := time.NewTicker(10 * time.Minute)
	defer t.Stop()

	for {
		select {
		case <-ctx.Done():
			return
		case job := <-s.jobCh:
			if err := s.monitorJobPodStatus(ctx, job); err != nil {
				g.Log().Errorf(ctx, "monitor job: %s status, err: %v", job.Name, err)
			}
		case <-t.C:
		}
	}
}

func (s *sAdaptor) monitorJobPodStatus(ctx context.Context, job *batchv1.Job) error {
	startTime := time.Now()

	defer func() {
		g.Log().Line().Infof(ctx, "it has taken %ds to create job:%s", time.Since(startTime)/time.Second, job.Name)
	}()

	labelSelector := fmt.Sprintf("run=%s", job.Name)

	watchFunc := func(options v1.ListOptions) (watch.Interface, error) {
		return s.c.WatchPod(ctx, job.Namespace, v1.ListOptions{
			LabelSelector: labelSelector,
		})
	}

	// RetryWatcher will make sure that in case the underlying watcher is closed (e.g. due to API timeout or etcd timeout)
	// it will get restarted from the last point without the consumer even knowing about it.
	// RetryWatcher does that by inspecting events and keeping track of resourceVersion.
	// Especially useful when using watch.UntilWithoutRetry where premature termination is causing issues and flakes.
	// Please note that this is not resilient to etcd cache not having the resource version anymore - you would need to
	// use Informers for that.
	w, err := toolsWatch.NewRetryWatcher("1", &cache.ListWatch{WatchFunc: watchFunc})
	if err != nil {
		return err
	}

	finished := make(chan struct{})

	// Once receiving finished signal, the `Stop` method will be called to stop the watch channel.
	go func() {
		<-finished
		w.Stop()
	}()

	defer func() {
		finished <- struct{}{}
	}()

	var podStatus corev1.PodStatus

	func() {
		for {
			select {
			case e, ok := <-w.ResultChan():
				if !ok {
					return
				}

				switch t := e.Object.(type) {
				case *corev1.Pod:
					podStatus = t.Status
				default:
				}

				if podStatus.Phase == corev1.PodRunning {
					return
				}
			case <-time.After(30 * time.Second):
				g.Log().Line().Errorf(ctx, "[watcher pod] job: %s timeout!!!", job.Name)

				return
			}
		}
	}()

	g.Log().Line().Infof(ctx, "[watcher pod] job: %s, pod status: %s", job.Name, podStatus.Phase)

	return nil
}

//nolint:unused
func (s *sAdaptor) monitorJobStatus(ctx context.Context, job *batchv1.Job) error {
	watchFunc := func(options v1.ListOptions) (watch.Interface, error) {
		// timeOut := int64(60)
		return s.c.WatchJob(ctx, job.Namespace, v1.ListOptions{
			// TimeoutSeconds:  &timeOut,
			ResourceVersion: job.ResourceVersion,
			LabelSelector:   fmt.Sprintf("run=%s", job.Name),
		})
	}

	// RetryWatcher will make sure that in case the underlying watcher is closed (e.g. due to API timeout or etcd timeout)
	// it will get restarted from the last point without the consumer even knowing about it.
	// RetryWatcher does that by inspecting events and keeping track of resourceVersion.
	// Especially useful when using watch.UntilWithoutRetry where premature termination is causing issues and flakes.
	// Please note that this is not resilient to etcd cache not having the resource version anymore - you would need to
	// use Informers for that.
	w, err := toolsWatch.NewRetryWatcher("1", &cache.ListWatch{WatchFunc: watchFunc})
	if err != nil {
		return err
	}

	finished := make(chan struct{})

	// Once receiving finished signal, the `Stop` method will be called to stop the watch channel.
	go func() {
		<-finished
		w.Stop()
	}()

	defer func() {
		finished <- struct{}{}
	}()

	var jobStatus batchv1.JobStatus

	func() {
		for {
			select {
			case e, ok := <-w.ResultChan():
				if !ok {
					return
				}

				jobStatus = e.Object.(*batchv1.Job).Status

				g.Log().Line().Infof(ctx, "[watcher] job: %s, active: %d", job.Name, jobStatus.Active)

				if jobStatus.Active > 0 {
					return
				}
			case <-time.After(30 * time.Second):
				g.Log().Line().Errorf(ctx, "[watcher] job: %s, active: %d", job.Name, jobStatus.Active)

				return
			}
		}
	}()

	g.Log().Line().Infof(ctx, "[watcher] job: %s, active: %d", job.Name, jobStatus.Active)

	return nil
}

func (s *sAdaptor) buildJobName(p *entity.AdaptorParam) string {
	if p.ScenarioID != "" {
		return fmt.Sprintf("model-job-%s", p.ScenarioID)
	}

	return fmt.Sprintf("model-job-%s-%s", p.TaskID, p.CaseID)
}

func (s *sAdaptor) buildJobEnvs(p *entity.AdaptorParam) []string {
	return []string{
		"ENABLE_SSL=true",
		fmt.Sprintf("TASK_ID=%s", p.TaskID),
		fmt.Sprintf("CASE_ID=%s", p.CaseID),
		fmt.Sprintf("SCENARIO_ID=%s", p.ScenarioID),
		fmt.Sprintf("ENGINE_ADDRESS=%s/sim-engine-service/%s", p.SimHost, p.ScenarioID),
	}
}

const (
	defaultVolumeName = "sim-model-log"
	defaultVolumePath = "/tmp"

	defaultNFSVolumeName = "nfs-data"
	defaultNFSPath       = "/mnt/nfs"
	defaultNFSServer     = "10.165.61.50"
	defaultNFSMountPath  = "/tmp/model-log"
	defaultContainerName = "vehicle-model"
)

func (s *sAdaptor) buildJobSpec(p *entity.AdaptorParam) *batchv1.Job {
	nfsServer := defaultNFSServer

	if s.nfsServer != "" {
		nfsServer = s.nfsServer
	}

	nfsPath := defaultNFSPath

	if s.nfsPath != "" {
		nfsPath = s.nfsPath
	}

	containers := make([]corev1.Container, 0, 1)
	envVars := make([]corev1.EnvVar, 0, len(p.JobEnvs))

	for _, e := range p.JobEnvs {
		fields := strings.SplitN(e, "=", 2)
		envVars = append(envVars, corev1.EnvVar{
			Name:  strings.ToUpper(fields[0]),
			Value: fields[1],
		})
	}

	containers = append(containers, corev1.Container{
		Name:            defaultContainerName,
		Image:           p.JobImage,
		ImagePullPolicy: corev1.PullIfNotPresent,
		Command:         p.JobCommand,
		Args:            p.JobArgs,
		Env:             envVars,
		VolumeMounts: []corev1.VolumeMount{
			{
				Name:      defaultVolumeName,
				MountPath: defaultVolumePath,
			},
			{
				Name:      defaultNFSVolumeName,
				MountPath: defaultNFSMountPath,
			},
		},
	})

	backOffLimit := int32(0)
	parallel := int32(1)
	jobTTL := int32(30)

	return &batchv1.Job{
		ObjectMeta: v1.ObjectMeta{
			Name:      p.JobName,
			Namespace: p.JobNamespace,
			Labels: map[string]string{
				"run": p.JobName,
			},
		},
		Spec: batchv1.JobSpec{
			Parallelism: &parallel,
			Template: corev1.PodTemplateSpec{
				ObjectMeta: v1.ObjectMeta{
					Labels: map[string]string{
						"run": p.JobName,
					},
				},
				Spec: corev1.PodSpec{
					ImagePullSecrets: []corev1.LocalObjectReference{
						{Name: "inner"},
					},
					NodeSelector: map[string]string{
						"node-gpu-t4": "True",
					},
					Containers:    containers,
					RestartPolicy: corev1.RestartPolicyNever,
					Volumes: []corev1.Volume{
						{
							Name: defaultVolumeName,
							VolumeSource: corev1.VolumeSource{
								EmptyDir: &corev1.EmptyDirVolumeSource{},
							},
						},
						{
							Name: defaultNFSVolumeName,
							VolumeSource: corev1.VolumeSource{
								NFS: &corev1.NFSVolumeSource{
									Server: nfsServer,
									Path:   nfsPath,
								},
							},
						},
					},
				},
			},
			BackoffLimit:            &backOffLimit,
			TTLSecondsAfterFinished: &jobTTL,
		},
	}
}
