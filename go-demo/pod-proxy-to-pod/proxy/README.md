# Build proxy-http-ws binary

```
make build
```

# Build image

```
make image
```

# Run the image as container

```
docker run -it --name proxy-http-ws registry.sensetime.com/beacon/tools/proxy-http-ws:dev-1 
```

# Enter the container

```
docker exec -it proxy-http-ws /bin/bash
```

# Send a request

```
curl http://10.4.196.107:31900/sim-engine-service/1/step
```

```
curl http://10.4.196.116:31900/sim-engine-service/1/step
```

```
// https
curl -k https://10.4.196.116:31901/echo-server/1/step

```