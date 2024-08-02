package k8s

import (
	"context"
	"fmt"

	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/lib/constant"
	v1 "k8s.io/apimachinery/pkg/apis/meta/v1"
	"k8s.io/apimachinery/pkg/apis/meta/v1/unstructured"
	"k8s.io/apimachinery/pkg/runtime/schema"
)

// https://github.com/traefik/traefik/blob/master/pkg/provider/kubernetes/crd/client.go
var (
	middlewareGVR = schema.GroupVersionResource{
		Group:    "traefik.containo.us",
		Version:  "v1alpha1",
		Resource: "middlewares",
	}

	ingressGVR = schema.GroupVersionResource{
		Group:    "traefik.containo.us",
		Version:  "v1alpha1",
		Resource: "ingressroutes",
	}
)

type RouteSimulationEngineParam struct {
	ScenarioID uint64
	TaskID     uint64
	CaseID     uint64
}

func (c *K8SClient) CreateTraefikMiddleware(ctx context.Context, namespace string, p *RouteSimulationEngineParam) error {
	middlewareName := fmt.Sprintf(constant.SimEngineMiddlewareFormat, p.ScenarioID)

	middleware := &unstructured.Unstructured{
		Object: map[string]interface{}{
			"apiVersion": "traefik.containo.us/v1alpha1",
			"kind":       "Middleware",
			"metadata": map[string]interface{}{
				"name": middlewareName,
			},
			"spec": map[string]interface{}{
				"stripPrefix": map[string]interface{}{
					"forceSlash": false,
					"prefixes":   []string{fmt.Sprintf(constant.SimEnginePathPrefixFormat, p.TaskID, p.CaseID)},
				},
			},
		},
	}

	_, err := c.DynamicClient.Resource(middlewareGVR).Namespace(namespace).Create(ctx, middleware, v1.CreateOptions{})

	return err
}

func (c *K8SClient) GetTraefikMiddleware(ctx context.Context, namespace, name string) (*unstructured.Unstructured, error) {
	return c.DynamicClient.Resource(middlewareGVR).Namespace(namespace).Get(ctx, name, v1.GetOptions{})
}

func (c *K8SClient) DeleteTraefikMiddleware(ctx context.Context, namespace, name string) error {
	return c.DynamicClient.Resource(middlewareGVR).Namespace(namespace).Delete(ctx, name, v1.DeleteOptions{})
}

func (c *K8SClient) CreateTraefikIngressRoute(ctx context.Context, namespace string, p *RouteSimulationEngineParam) error {
	servicePathPrefixName := fmt.Sprintf(constant.SimEnginePathPrefixFormat, p.TaskID, p.CaseID)
	serviceName := fmt.Sprintf(constant.SimEngineJobServiceFormat, p.ScenarioID)
	ingressRouteName := fmt.Sprintf(constant.SimEngineIngressRouteFormat, p.ScenarioID)
	middlewareName := fmt.Sprintf(constant.SimEngineMiddlewareFormat, p.ScenarioID)

	ingressRoute := &unstructured.Unstructured{
		Object: map[string]interface{}{
			"apiVersion": "traefik.containo.us/v1alpha1",
			"kind":       "IngressRoute",
			"metadata": map[string]interface{}{
				"name": ingressRouteName,
			},
			"spec": map[string]interface{}{
				"entryPoints": []string{"websecure"},
				"routes": []map[string]interface{}{
					{
						"kind":  "Rule",
						"match": fmt.Sprintf("PathPrefix(`%s`)", servicePathPrefixName),
						"middlewares": []map[string]interface{}{
							{
								"name":      middlewareName,
								"namespace": namespace,
							},
						},
						"services": []map[string]interface{}{
							{
								"kind":      "Service",
								"name":      serviceName,
								"namespace": namespace,
								"port":      constant.DefaultServiceExposePort,
							},
						},
					},
				},
			},
		},
	}

	_, err := c.DynamicClient.Resource(ingressGVR).Namespace(namespace).Create(ctx, ingressRoute, v1.CreateOptions{})

	return err
}

func (c *K8SClient) GetTraefikIngressRoute(ctx context.Context, namespace, name string) (*unstructured.Unstructured, error) {
	return c.DynamicClient.Resource(ingressGVR).Namespace(namespace).Get(ctx, name, v1.GetOptions{})
}

func (c *K8SClient) DeleteTraefikIngressRoute(ctx context.Context, namespace, name string) error {
	return c.DynamicClient.Resource(ingressGVR).Namespace(namespace).Delete(ctx, name, v1.DeleteOptions{})
}
