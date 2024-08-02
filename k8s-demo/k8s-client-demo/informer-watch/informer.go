package main

import (
	"fmt"
	"os"
	"os/signal"
	"path/filepath"
	"syscall"
	"time"

	v1 "k8s.io/api/core/v1"
	"k8s.io/client-go/informers"
	"k8s.io/client-go/kubernetes"
	"k8s.io/client-go/tools/cache"
	"k8s.io/client-go/tools/clientcmd"
)

func main() {

	home, exists := os.LookupEnv("HOME")
	if !exists {
		home = "/root"
	}

	kubeconfig := filepath.Join(home, ".kube", "config")
	config, err := clientcmd.BuildConfigFromFlags("", kubeconfig)
	if err != nil {
		panic(err)
	}

	// 创建 Kubernetes 客户端
	clientset, err := kubernetes.NewForConfig(config)
	if err != nil {
		panic(err)
	}

	// 创建共享 Informer 工厂
	// 使用 informer.NewSharedInformerFactory 方法创建一个共享 Informer 工厂。
	// 参数 clientset 是一个 kubernetes.Clientset 类型的对象，它用于与 Kubernetes API 进行通信，执行各种操作。
	// 这个 clientset 对象会被共享 Informer 工厂使用来与 Kubernetes API 进行交互。
	// 参数 time.Second*30 是一个时间间隔，用于指定共享 Informer 工厂在同步资源时的刷新间隔。
	// 在这个例子中，我们将刷新间隔设置为 30 秒，这意味着共享 Informer 工厂将每 30 秒从 Kubernetes API 中同步一次资源的状态。
	informerFactory := informers.NewSharedInformerFactory(clientset, time.Second*30)

	// 创建 Pod Informer
	// 在这行代码中，我们首先通过 informerFactory.Core() 来获取 CoreV1Informer，这是用于创建 Kubernetes 核心（Core）资源的 Informer 接口。
	// 然后，我们通过调用 V1() 来获取 v1Informer，这是 Kubernetes Core API 的 V1 版本 Informer。
	// 接下来，我们调用 Pods() 来创建 Pod 的 Informer，表示我们想要监听 Pod 资源的变化。
	// 通过创建 Pod 的 Informer，我们可以轻松地监听 Kubernetes 集群中 Pod 资源的添加、更新和删除事件，并定义相应的处理函数来处理这些事件。
	podInformer := informerFactory.Core().V1().Pods()

	// 定义添加事件处理函数
	// podInformer.Informer().AddEventHandler 方法用于将事件处理程序（event handler）添加到 Pod Informer 中。
	// cache.ResourceEventHandlerFuncs 结构体，并在其中定义了三个事件处理函数：AddFunc、UpdateFunc 和 DeleteFunc。
	podInformer.Informer().AddEventHandler(cache.ResourceEventHandlerFuncs{
		// AddFunc 用于处理 Pod 添加事件。当有新的 Pod 被创建时，这个函数会被调用，并传入新增的 Pod 对象作为参数。
		// 在这个示例中，我们将该 Pod 的命名空间和名称打印出来，以表示该 Pod 已经被添加。
		AddFunc: func(obj interface{}) {
			// 处理 Pod 添加事件
			pod := obj.(*v1.Pod)
			fmt.Printf("Pod added: %s/%s\n", pod.Namespace, pod.Name)
		},

		// UpdateFunc 用于处理 Pod 更新事件。当已有的 Pod 发生更新时，这个函数会被调用，并传入旧的 Pod 对象和新的 Pod 对象作为参数。
		// 在这个示例中，我们将新的 Pod 的命名空间和名称打印出来，以表示该 Pod 已经被更新。
		UpdateFunc: func(oldObj, newObj interface{}) {
			// 处理 Pod 更新事件
			oldPod := oldObj.(*v1.Pod)
			newPod := newObj.(*v1.Pod)
			fmt.Printf("Pod updated(old): %s/%s\n", oldPod.Namespace, oldPod.Name)
			fmt.Printf("Pod updated(new): %s/%s\n", newPod.Namespace, newPod.Name)
		},
		// DeleteFunc 用于处理 Pod 删除事件。当 Pod 被删除时，这个函数会被调用，并传入被删除的 Pod 对象作为参数。
		// 在这个示例中，我们将被删除的 Pod 的命名空间和名称打印出来，以表示该 Pod 已经被删除。
		DeleteFunc: func(obj interface{}) {
			// 处理 Pod 删除事件
			pod := obj.(*v1.Pod)
			fmt.Printf("Pod deleted: %s/%s\n", pod.Namespace, pod.Name)
		},
	})

	// 创建了一个类型为 chan struct{} 的 stopCh 变量，用于控制 Informer 的启动和停止。当我们想要停止 Informer 时，可以向 stopCh 发送一个关闭信号。
	stopCh := make(chan struct{})

	// 这行代码用于启动 Informer。
	informerFactory.Start(stopCh)

	// 创建了一个类型为 chan os.Signal 的 signalCh 变量，用于接收操作系统的信号。
	signalCh := make(chan os.Signal, 1)

	//使用 signal.Notify(signalCh, syscall.SIGINT, syscall.SIGTERM) 方法来注册我们感兴趣的信号类型。
	// 在这个例子中，我们注册了 SIGINT 和 SIGTERM 信号，分别表示用户发送的终止信号和进程终止信号。
	signal.Notify(signalCh, syscall.SIGINT, syscall.SIGTERM)

	//<-signalCh 这行代码会阻塞当前线程，直到接收到一个信号。一旦收到信号，代码将从阻塞中恢复，继续执行后续的逻辑。
	<-signalCh

	// 停止 Informer
	close(stopCh)
}
