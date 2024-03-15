package main

import (
	"context"
	"encoding/json"
	"flag"
	"fmt"

	metav1 "k8s.io/apimachinery/pkg/apis/meta/v1"
	"k8s.io/client-go/kubernetes"
	"k8s.io/client-go/tools/clientcmd"
	"k8s.io/klog"
)

func main() {
	var kubeconfig string
	var master string

	flag.StringVar(&kubeconfig, "kubeconfig", "/home/SENSETIME/dingximing/.kube/config", "absolute path to the kubeconfig file")
	flag.StringVar(&master, "master", "", "master url")
	flag.Parse()

	config, err := clientcmd.BuildConfigFromFlags(master, kubeconfig)
	if err != nil {
		klog.Errorln(err)
	}
	clientset, err := kubernetes.NewForConfig(config)
	if err != nil {
		klog.Errorln(err)
	}
	pods, err := clientset.CoreV1().Pods("app").List(context.TODO(), metav1.ListOptions{})
	if err != nil {
		panic(err.Error())
	}

	data, _ := json.MarshalIndent(pods, "", "  ")
	fmt.Println("==============")
	fmt.Printf("%s\n", string(data))
	fmt.Println("==============")

}
