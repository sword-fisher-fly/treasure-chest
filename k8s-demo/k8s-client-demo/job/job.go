package main

import (
	"context"
	"flag"
	"fmt"
	"log"
	"os"
	"path/filepath"
	"strings"
	"time"

	batchv1 "k8s.io/api/batch/v1"
	v1 "k8s.io/api/core/v1"
	metav1 "k8s.io/apimachinery/pkg/apis/meta/v1"
	kubernetes "k8s.io/client-go/kubernetes"
	clientcmd "k8s.io/client-go/tools/clientcmd"
)

func connectToK8s() *kubernetes.Clientset {
	home, exists := os.LookupEnv("HOME")
	if !exists {
		home = "/root"
	}

	configPath := filepath.Join(home, ".kube", "config")

	config, err := clientcmd.BuildConfigFromFlags("", configPath)
	if err != nil {
		log.Fatalln("failed to create K8s config")
	}

	clientset, err := kubernetes.NewForConfig(config)
	if err != nil {
		log.Fatalln("Failed to create K8s clientset")
	}

	return clientset
}

func launchK8sJob(clientset *kubernetes.Clientset, jobName *string, image *string, cmd *string, args *string) {
	const (
		defaultNamespace = "default"
		defaultLabel     = "label-job"
	)

	jobs := clientset.BatchV1().Jobs(defaultNamespace)
	var backOffLimit int32 = 0
	var ttl int32 = 10

	// defer func() {
	// 	log.Println("clean up resource of the job")
	// 	jobs.Delete(context.TODO(), *jobName, metav1.DeleteOptions{})
	// }()

	jobSpec := &batchv1.Job{
		ObjectMeta: metav1.ObjectMeta{
			Name:      *jobName,
			Namespace: defaultNamespace,
		},
		Spec: batchv1.JobSpec{
			Template: v1.PodTemplateSpec{
				ObjectMeta: metav1.ObjectMeta{
					Labels: map[string]string{
						"run": defaultLabel,
					},
				},
				Spec: v1.PodSpec{
					Containers: []v1.Container{
						{
							Name:    *jobName,
							Image:   *image,
							Command: strings.Split(*cmd, " "),
							Args:    []string{*args},
						},
					},
					RestartPolicy: v1.RestartPolicyNever,
				},
			},
			BackoffLimit:            &backOffLimit,
			TTLSecondsAfterFinished: &ttl,
		},
	}

	_, err := jobs.Create(context.TODO(), jobSpec, metav1.CreateOptions{})
	if err != nil {
		log.Fatalf("Failed to create K8s job, err: %v", err)
	}

	//print job details
	log.Println("Created K8s job successfully")

	pods := clientset.CoreV1().Pods(defaultNamespace)
	w, err := pods.Watch(context.Background(), metav1.ListOptions{
		LabelSelector: fmt.Sprintf("run=%s", defaultLabel),
	})
	if err != nil {
		log.Panicf("failed to create pod watcher, err: %v", err)
	}

	var podStatus v1.PodStatus

	func() {
		for {
			select {
			case event, ok := <-w.ResultChan():
				if !ok {
					fmt.Println("result chan has been closed.")
					return
				}

				fmt.Printf("event.Object: %T\n", event.Object)

				switch t := event.Object.(type) {
				case *v1.Pod:
					podStatus = t.Status

					fmt.Printf("pod phase: %s\n", podStatus.Phase)

					if podStatus.Phase == v1.PodRunning {
						fmt.Println("@@@@   pod is running  @@@@")
						w.Stop()
					}

					if podStatus.Phase == v1.PodSucceeded {
						fmt.Println("@@@@   pod succeeded  @@@@")

						return
					}
				default:

				}
				// podStatus = event.Object.(*v1.Pod).Status

				// data, _ := json.MarshalIndent(podStatus, "", "  ")
				// fmt.Printf("pod marshal: %s\n", string(data))

			case <-time.After(30 * time.Second):
				fmt.Println("timeout to wait for pod active")
			}
		}
	}()

	// fmt.Println("watcher stop is called")

	// w.Stop()

	// w, err := jobs.Watch(context.TODO(), metav1.ListOptions{})
	// if err != nil {
	// 	log.Printf("failed to create job watcher, err: %v", err)
	// }

	// var jobStatus batchv1.JobStatus

	// func() {
	// 	for {
	// 		select {
	// 		case event, ok := <-w.ResultChan():
	// 			if !ok {
	// 				fmt.Println("result chan has been closed.")
	// 				return
	// 			}

	// 			jobStatus = event.Object.(*batchv1.Job).Status

	// 			if jobStatus.Active > 0 {
	// 				fmt.Printf("job: active=%d, successful=%d, failed=%d\n", jobStatus.Active, jobStatus.Succeeded, jobStatus.Failed)
	// 				// w.Stop()
	// 			}

	// 			data, _ := json.MarshalIndent(jobStatus, "", "  ")
	// 			fmt.Printf("job marshal: %s\n", string(data))

	// 			if jobStatus.Ready != nil && *jobStatus.Ready > 0 {
	// 				fmt.Printf("job: ready=%d\n", *jobStatus.Ready)
	// 				w.Stop()
	// 			}
	// 		case <-time.After(30 * time.Second):
	// 			fmt.Println("timeout to wait for pod active")
	// 			w.Stop()
	// 		}
	// 	}
	// }()
}

func main() {
	jobName := flag.String("jobname", "test-job", "The name of the job")
	containerImage := flag.String("image", "ubuntu:latest", "Name of the container image")
	entryCommand := flag.String("command", "ls", "The command to run inside the container")
	argument := flag.String("args", "", "The arguments passed with the command")

	flag.Parse()

	clientset := connectToK8s()
	launchK8sJob(clientset, jobName, containerImage, entryCommand, argument)

	select {}
}
