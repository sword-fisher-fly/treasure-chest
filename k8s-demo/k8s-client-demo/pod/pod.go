package main

import (
	"context"
	"flag"
	"fmt"
	"path/filepath"
	"time"

	"k8s.io/client-go/kubernetes"
	"k8s.io/client-go/tools/clientcmd"
	"k8s.io/client-go/util/homedir"

	corev1 "k8s.io/api/core/v1"
	metav1 "k8s.io/apimachinery/pkg/apis/meta/v1"
	"k8s.io/apimachinery/pkg/watch"
)

const (
	defaultNamespace = "default"
	defaultPodName   = "test-nginx-pod"

	defaultContainerName = "nginx"
	defaultImageName     = "nginx:1.14.2"
)

func CreatePod() error {
	var (
		w watch.Interface
	)

	req := &corev1.Pod{
		TypeMeta: metav1.TypeMeta{
			Kind:       "Pod",
			APIVersion: "v1",
		},
		ObjectMeta: metav1.ObjectMeta{
			Name:      defaultPodName,
			Namespace: defaultNamespace,
		},
		Spec: corev1.PodSpec{
			Containers: []corev1.Container{
				{
					Name:  defaultContainerName,
					Image: defaultImageName,
					Ports: []corev1.ContainerPort{
						{
							Name:          "web",
							ContainerPort: 80,
						},
					},
				},
			},
			Volumes: []corev1.Volume{},
		},
	}

	var kubeconfig *string
	if home := homedir.HomeDir(); home != "" {
		kubeconfig = flag.String("kubeconfig", filepath.Join(home, ".kube", "config"), "(optional) absolute path to the kubeconfig file")
	} else {
		kubeconfig = flag.String("kubeconfig", "", "absolute path to the kubeconfig file")
	}

	config, err := clientcmd.BuildConfigFromFlags("", *kubeconfig)
	if err != nil {
		panic(err)
	}

	cli, err := kubernetes.NewForConfig(config)
	if err != nil {
		panic(err)
	}

	ctx := context.Background()

	resp, err := cli.CoreV1().Pods(defaultNamespace).Create(ctx, req, metav1.CreateOptions{})
	if err != nil {
		panic(err)
	}

	fmt.Printf("Pod created: %v", *resp)

	defer func() {
		fmt.Printf("Pod deleted: %s\n", defaultPodName)

		_ = cli.CoreV1().Pods(defaultNamespace).Delete(ctx, defaultPodName, metav1.DeleteOptions{})
	}()

	w, err = cli.CoreV1().Pods(defaultNamespace).Watch(ctx, metav1.ListOptions{
		Watch:           true,
		ResourceVersion: resp.ResourceVersion,
		FieldSelector:   fmt.Sprintf("metadata.name=%s", defaultPodName),
	})
	if err != nil {
		return err
	}

	var status corev1.PodStatus

	func() {
		for {
			select {
			case events, ok := <-w.ResultChan():
				if !ok {
					return
				}
				status = events.Object.(*corev1.Pod).Status
				fmt.Println("Pod status:", status.Phase)
				if status.Phase != corev1.PodPending {
					w.Stop()
				}
			case <-time.After(30 * time.Second):
				fmt.Println("timeout to wait for pod active")
				w.Stop()
			}
		}
	}()

	if status.Phase != corev1.PodRunning {
		return fmt.Errorf("pod is unavailable: %v", status.Phase)
	}

	return nil
}

func main() {
	err := CreatePod()
	if err != nil {
		fmt.Println("CreatePod error: ", err)
	}
}
