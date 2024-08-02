package k8s

import (
	"context"

	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	batchv1 "k8s.io/api/batch/v1"
	corev1 "k8s.io/api/core/v1"
	kubeerrors "k8s.io/apimachinery/pkg/api/errors"
	v1 "k8s.io/apimachinery/pkg/apis/meta/v1"
	"k8s.io/apimachinery/pkg/watch"
	"k8s.io/client-go/dynamic"
	"k8s.io/client-go/kubernetes"
	restclient "k8s.io/client-go/rest"
)

type K8SClient struct {
	*kubernetes.Clientset
	*dynamic.DynamicClient
}

func NewK8SClient(ctx context.Context) (*K8SClient, error) {
	logger := cmlog.Extract(ctx)

	cfg, err := restclient.InClusterConfig()
	if err != nil {
		logger.Panicf("failed to create k8s client, err: %v", err)
	}

	cli, err := kubernetes.NewForConfig(cfg)
	if err != nil {
		logger.Panicf("failed to create k8s client, err: %v", err)
	}

	c := &K8SClient{Clientset: cli, DynamicClient: dynamic.New(cli.RESTClient())}

	return c, nil
}

func (c *K8SClient) ListNamespace(ctx context.Context) ([]string, error) {
	namespaces, err := c.CoreV1().Namespaces().List(ctx, v1.ListOptions{})
	if err != nil {
		return nil, err
	}

	ns := make([]string, 0, len(namespaces.Items))
	for _, v := range namespaces.Items {
		ns = append(ns, v.Name)
	}

	return ns, nil
}

func (c *K8SClient) CreateJob(ctx context.Context, namespace string, job *batchv1.Job) (*batchv1.Job, error) {
	return c.BatchV1().
		Jobs(namespace).
		Create(ctx, job, v1.CreateOptions{})
}

func (c *K8SClient) WatchJob(ctx context.Context, namespace string, option v1.ListOptions) (watch.Interface, error) {
	return c.BatchV1().Jobs(namespace).Watch(ctx, option)
}

func (c *K8SClient) GetJob(ctx context.Context, namespace, jobName string) (*batchv1.Job, error) {
	return c.BatchV1().
		Jobs(namespace).
		Get(ctx, jobName, v1.GetOptions{})
}

func (c *K8SClient) DeleteJob(ctx context.Context, namespace, jobName string) error {
	return c.BatchV1().
		Jobs(namespace).
		Delete(ctx, jobName, v1.DeleteOptions{
			PropagationPolicy: Point(v1.DeletePropagationForeground),
		})
}

func (c *K8SClient) CreatePod(ctx context.Context, namespace string, pod *corev1.Pod) (*corev1.Pod, error) {
	return c.CoreV1().Pods(namespace).Create(ctx, pod, v1.CreateOptions{})
}

func (c *K8SClient) WatchPod(ctx context.Context, namespace string, option v1.ListOptions) (watch.Interface, error) {
	return c.CoreV1().Pods(namespace).Watch(ctx, option)
}

func (c *K8SClient) GetPod(ctx context.Context, namespace string, name string) (*corev1.Pod, error) {
	return c.CoreV1().Pods(namespace).Get(ctx, name, v1.GetOptions{})
}

func (c *K8SClient) DeletePod(ctx context.Context, namespace string, name string) error {
	return c.CoreV1().Pods(namespace).Delete(ctx, name, v1.DeleteOptions{})
}

func (c *K8SClient) CreateService(ctx context.Context, namespace string, service *corev1.Service) error {
	_, err := c.CoreV1().Services(namespace).Create(ctx, service, v1.CreateOptions{})

	return err
}

func (c *K8SClient) GetService(ctx context.Context, namespace string, name string) (*corev1.Service, error) {
	return c.CoreV1().Services(namespace).Get(ctx, name, v1.GetOptions{})
}

func (c *K8SClient) DeleteService(ctx context.Context, namespace, name string) error {
	return c.CoreV1().Services(namespace).Delete(ctx, name, v1.DeleteOptions{})
}

func IsNotFound(err error) bool {
	statErr, ok := err.(*kubeerrors.StatusError)
	if !ok {
		return false
	}

	if statErr.ErrStatus.Code == 404 {
		return true
	}

	return false
}

type PointAble interface {
	// string |
	// 	int | int64 | int32 | uint | uint64 |
	// 	float32 | float64 |
	// 	time.Time | time.Duration
}

func Point[T PointAble](v T) *T {
	return &v
}
