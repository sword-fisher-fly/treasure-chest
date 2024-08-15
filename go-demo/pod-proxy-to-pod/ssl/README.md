# Create resource as the following
```

kubectl apply -f ns.yaml
kubectl apply -f role-binding.yaml 
kubectl apply -f traefik.yaml 
kubectl apply -f proxy.yaml

kubectl apply -f password-secret.yaml 
kubectl apply -f engine.yaml 

```

# Deploy engine and model on the same cluster

```
kmatrix apply -f ns.yaml
kmatrix apply -f role-binding.yaml 
kmatrix apply -f traefik.yaml 
kmatrix apply -f proxy.yaml

kmatrix apply -f password-secret.yaml 
kmatrix apply -f engine.yaml 

```


# Ping engine-ws

```
curl -k https://10.4.196.107:31901/sim-engine-service/1/ping


```
