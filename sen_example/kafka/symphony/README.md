
```
   $kubectl exec -it kafka-default-0 -n component /bin/bash

###
   /opt/kafka/bin/kafka-console-consumer.sh --bootstrap-server 127.0.0.1:9092 --topic device-state-connector  --consumer.config  /opt/kafka/config/sasl.properties

   /opt/kafka/bin/kafka-console-consumer.sh --bootstrap-server 127.0.0.1:9092 --topic v2x-event  --consumer.config  /opt/kafka/config/sasl.properties

### 
   ${GOROOT}/bin/go test -timeout 3000s -run ^TestSendEvent$ example/kafka/symphony -v
   ${GOROOT}/bin/go test -timeout 3000s -run ^TestMockSendSymphonyData$ example/kafka/symphony
```
