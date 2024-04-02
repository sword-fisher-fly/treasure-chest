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
	"k8s.io/apimachinery/pkg/watch"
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
	jobs := clientset.BatchV1().Jobs("default")
	var backOffLimit int32 = 0
	var ttl int32 = 10

	defer func() {
		log.Println("clean up resource of the job")
		jobs.Delete(context.TODO(), *jobName, metav1.DeleteOptions{})
	}()

	jobSpec := &batchv1.Job{
		ObjectMeta: metav1.ObjectMeta{
			Name:      *jobName,
			Namespace: "default",
		},
		Spec: batchv1.JobSpec{
			Template: v1.PodTemplateSpec{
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

	w, err := jobs.Watch(context.TODO(), metav1.ListOptions{})
	if err != nil {
		log.Printf("failed to create job watcher, err: %v", err)
	}

	var job *batchv1.Job

	func() {
		for {
			select {
			case event, ok := <-w.ResultChan():
				if !ok {
					fmt.Println("result chan has been closed.")
					return
				}
				job = event.Object.(*batchv1.Job)

				fmt.Printf("event.Object: %T\n", job)
				fmt.Println("Job status.active:", job.Status.Active)

				if event.Type == watch.Deleted {
					fmt.Printf("Event type: %v\n", watch.Deleted)
					w.Stop()
				}
			case <-time.After(30 * time.Second):
				fmt.Println("timeout to wait for pod active")
				w.Stop()
			}
		}
	}()
}

func main() {
	jobName := flag.String("jobname", "test-job", "The name of the job")
	containerImage := flag.String("image", "ubuntu:latest", "Name of the container image")
	entryCommand := flag.String("command", "ls", "The command to run inside the container")
	argument := flag.String("args", "", "The arguments passed with the command")

	flag.Parse()

	clientset := connectToK8s()
	launchK8sJob(clientset, jobName, containerImage, entryCommand, argument)

}
