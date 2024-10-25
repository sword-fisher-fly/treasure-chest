{{/*
Return components enviroment variables
{{ include "common.senseauto.components.envVars" $ }}
*/}}
{{- define "common.senseauto.components.envVars" -}}
{{- if .Values.envVars -}}
{{- if .Values.envVars.sqldb }}
{{- if eq .Values.envVars.sqldb.dbtype "mysql" }}
- name: MYSQL_ADDRESS
  value: {{ .Values.envVars.sqldb.address }}
- name: MYSQL_DATABASE
  value: {{ default "app_device" .Values.envVars.sqldb.dbname }}
- name: MYSQL_USERNAME
  valueFrom:
    secretKeyRef:
      name: {{ default "password-secrets" .Values.envVars.sqldb.secret }}
      key: {{  default "mysql_root_username" .Values.envVars.sqldb.username }}
- name: MYSQL_PASSWORD
  valueFrom:
    secretKeyRef:
      name: {{ default "password-secrets" .Values.envVars.sqldb.secret }}
      key: {{ default "mysql_root_password" .Values.envVars.sqldb.password }}
{{- end }}
{{- if eq .Values.envVars.sqldb.dbtype "postgres" }}
- name: POSTGRES_ADDRESS
  value: {{ .Values.envVars.sqldb.address }}
- name: POSTGRES_DATABASE
  value: {{ default "app_device" .Values.envVars.sqldb.dbname }}
- name: POSTGRES_USERNAME
  valueFrom:
    secretKeyRef:
      name: {{ default "password-secrets" .Values.envVars.sqldb.secret }}
      key: {{ default "postgresql_root_username" .Values.envVars.sqldb.username }}
- name: POSTGRES_PASSWORD
  valueFrom:
    secretKeyRef:
      name: {{ default "password-secrets" .Values.envVars.sqldb.secret }}
      key: {{ default "postgresql_root_password" .Values.envVars.sqldb.password }}
{{- end }}
{{- end }}
{{- if .Values.envVars.redis }}
- name: REDIS_ADDRESS
  value: {{ .Values.envVars.redis.address | join (default ";" .Values.envVars.redis.address_separator )}}
- name: REDIS_PASSWORD
  valueFrom:
    secretKeyRef:
      name: {{ .Values.envVars.redis.secret }}
      key: {{ default "redis_admin_password" .Values.envVars.redis.password }}
{{- end }}
{{- if .Values.envVars.zookeeper }}
- name: ZOOKEEPER_SERVERS
  value: {{ .Values.envVars.zookeeper.address | join (default ";" .Values.envVars.zookeeper.address_separator ) }}
- name: ZOOKEEPER_USERNAME
  valueFrom:
    secretKeyRef:
      name: {{ .Values.envVars.zookeeper.secret }}
      key: {{ default "zookeeper_admin_username" .Values.envVars.zookeeper.username  }}
- name: ZOOKEEPER_PASSWORD
  valueFrom:
    secretKeyRef:
      name: {{ .Values.envVars.zookeeper.secret }}
      key: {{ default "zookeeper_admin_password" .Values.envVars.zookeeper.password  }}
{{- end }}
{{- if .Values.envVars.kafka }}
- name: KAFKA_BROKERS
  value: {{ .Values.envVars.kafka.brokers | join (default ";" .Values.envVars.kafka.brokers_separator ) }}
- name: KAFKA_USERNAME
  valueFrom:
    secretKeyRef:
      name: {{ .Values.envVars.kafka.secret }}
      key: {{ default "kafka_admin_username" .Values.envVars.kafka.username  }}
- name: KAFKA_PASSWORD
  valueFrom:
    secretKeyRef:
      name: {{ .Values.envVars.kafka.secret }}
      key: {{ default "kafka_admin_password" .Values.envVars.kafka.password  }}
{{- end -}}
{{- if .Values.envVars.minio }}
- name: MINIO_ENDPOINT
  value: {{ .Values.envVars.minio.endpoint }}
- name: MINIO_ACCESS_KEY
  valueFrom:
    secretKeyRef:
      name: {{ .Values.envVars.minio.secret }}
      key: {{ default "minio_admin_access_key" .Values.envVars.minio.accessKey }}
- name: MINIO_SECRET_KEY
  valueFrom:
    secretKeyRef:
      name: {{ .Values.envVars.minio.secret }}
      key: {{ default "minio_admin_secret_key" .Values.envVars.minio.secretKey }}
{{- end }}
{{- if .Values.envVars.osg }}
- name: OSG_ENDPOINT
  value: {{ .Values.envVars.osg.endpoint }}
- name: OSG_ACCESS_KEY
  valueFrom:
    secretKeyRef:
      name: {{ .Values.envVars.osg.secret }}
      key: {{ default "osg_signature_access_key" .Values.envVars.osg.accessKey }}
- name: OSG_SECRET_KEY
  valueFrom:
    secretKeyRef:
      name: {{ .Values.envVars.osg.secret }}
      key: {{ default "osg_signature_secret_key" .Values.envVars.osg.secretKey }}
{{- end }}
{{- if .Values.envVars.cassandra }}
- name: CASSANDRA_HOSTS
  value: {{ .Values.envVars.cassandra.hosts | join ";" }}
- name: CASSANDRA_USER
  valueFrom:
    secretKeyRef:
      name: {{ .Values.envVars.cassandra.secret }}
      key: {{ default "cassandra_admin_username" .Values.envVars.cassandra.username }}
- name: CASSANDRA_PASSWORD
  valueFrom:
    secretKeyRef:
      name: {{ .Values.envVars.cassandra.secret }}
      key: {{ default "cassandra_admin_password" .Values.envVars.cassandra.password }}
{{- end }}
{{- if .Values.envVars.emqx }}
{{- if .Values.envVars.emqx.mqtt }}
- name: MQTT_BROKER
  value: {{ .Values.envVars.emqx.mqtt.broker }}
- name: MQTT_PORT
  value: {{ .Values.envVars.emqx.mqtt.port | quote }}
- name: MQTT_USERNAME
  valueFrom:
    secretKeyRef:
      name: {{ .Values.envVars.emqx.mqtt.secret }}
      key: {{ default "mqtt_username" .Values.envVars.emqx.mqtt.username  }}
- name: MQTT_PASSWORD
  valueFrom:
    secretKeyRef:
      name: {{ .Values.envVars.emqx.mqtt.secret }}
      key: {{ default "mqtt_password" .Values.envVars.emqx.mqtt.password  }}
{{- end }}
{{- end }}
{{- if .Values.envVars.sms }}
- name: SMS_ALI_REGION
  valueFrom:
    secretKeyRef:
      name: {{ .Values.envVars.sms.secret }}
      key: {{ default "sms-ali-region" .Values.envVars.sms.region }}
- name: SMS_ALI_ACCESS_KEY
  valueFrom:
    secretKeyRef:
      name: {{ .Values.envVars.sms.secret }}
      key: {{ default "sms-ali-access-key" .Values.envVars.sms.accessKey }}
- name: SMS_ALI_ACCESS_SECRET
  valueFrom:
    secretKeyRef:
      name: {{ .Values.envVars.sms.secret }}
      key: {{ default "sms-ali-access-secret" .Values.envVars.sms.secretKey }}
{{- end }}
{{- if .Values.envVars.es }}
- name: ES_ADDRESS
  value: {{ .Values.envVars.es.address | join (default ";" .Values.envVars.es.address_separator )}}
{{- if .Values.envVars.es.username }}
- name: ES_USERNAME
  valueFrom:
    secretKeyRef:
      name: {{ .Values.envVars.es.secret }}
      key: {{ default "es_username" .Values.envVars.es.username  }}
{{- end }}
{{- if .Values.envVars.es.password }}
- name: ES_PASSWORD
  valueFrom:
    secretKeyRef:
      name: {{ .Values.envVars.es.secret }}
      key: {{ default "es_password" .Values.envVars.es.password  }}
{{- end }}
{{- end }}
{{- end -}}
{{- end -}}

{{/*
Return components configmaps
{{ include "common.senseauto.components.configmaps" $ }}
*/}}
{{- define "common.senseauto.components.configmaps" -}}
{{- if .Values.envVars -}}
{{- if .Values.envVars.sqldb }}
sqldb:
  dbtype: {{ .Values.envVars.sqldb.dbtype }}
  username: root
  password: root
  protocol: tcp
  addr: localhost:3306
  dbname: {{ .Values.envVars.sqldb.dbname }}
  param: {{ .Values.envVars.sqldb.param }}
  show_stats: {{ .Values.envVars.sqldb.show_stats }}
  verbose: {{ .Values.envVars.sqldb.verbose }}
  create_db: {{ default false .Values.envVars.sqldb.create_db }}
{{- end }}
{{- if .Values.envVars.redis }}
redis:
  type: {{ .Values.envVars.redis.type }}
  {{- if eq .Values.envVars.redis.type "single" }}
  single:
    username: {{ .Values.envVars.redis.username }}
    password: root
    addr: localhost:6379
    db: 1
  {{- end }}
  {{- if eq .Values.envVars.redis.type "sentinel" }}
  sentinel:
    master: "mymaster"
    addrs:
      - localhost:26379
    username: {{ .Values.envVars.redis.username }}
    password: root
    db: 1
  {{- end }}
{{- end }}
{{- if .Values.envVars.zookeeper }}
zookeeper:
  servers:
    - localhost
  timeout: 10
  username: root
  password: root
{{- end }}
{{- if .Values.envVars.kafka }}
kafka:
  {{- if .Values.envVars.kafka.version }}
  version: {{ .Values.envVars.kafka.version }}
  {{- end }}
  brokers:
    - localhost:9092
  username: root
  password: root
  {{- if .Values.envVars.kafka.sasl_mechanism }}
  sasl_mechanism: {{ .Values.envVars.kafka.sasl_mechanism }}
  {{- end }}
  verbose: {{ .Values.envVars.kafka.verbose }}
  {{- if .Values.envVars.kafka.topics }}
  topics: {{ include "common.tplvalues.render" (dict "value" .Values.envVars.kafka.topics "context" $) | nindent 4 }}
  {{- end }}
  {{- if .Values.envVars.kafka.writer }}
  writer: {{ include "common.tplvalues.render" (dict "value" .Values.envVars.kafka.writer "context" $) | nindent 4 }}
  {{- end }}
  {{- if .Values.envVars.kafka.reader }}
  reader: {{ include "common.tplvalues.render" (dict "value" .Values.envVars.kafka.reader "context" $) | nindent 4 }}
  {{- end }}
{{- end }}
{{- if .Values.envVars.minio }}
minio:
  endpoint: localhost:9000
  {{- if .Values.envVars.minio.external_endpoint }}
  external_endpoint: {{ .Values.envVars.minio.external_endpoint }}
  {{- end }}
  access_key: root
  secret_key: root
  token: ""
  secure: false
  {{- if .Values.envVars.minio.buckets }}
  buckets: {{ include "common.tplvalues.render" (dict "value" .Values.envVars.minio.buckets "context" $) | nindent 4 }}
  {{- end }}
{{- end }}
{{- if .Values.envVars.osg }}
osg:
  endpoint: localhost:8088
  {{- if .Values.envVars.osg.signatures }}
  signatures: {{ include "common.tplvalues.render" (dict "value" .Values.envVars.osg.signatures "context" $) | nindent 4 }}
  {{- end }}
  {{- if .Values.envVars.osg.buckets }}
  buckets: {{ include "common.tplvalues.render" (dict "value" .Values.envVars.osg.buckets "context" $) | nindent 4 }}
  {{- end }}
{{- end }}
{{- if .Values.envVars.cassandra }}
cassandra:
  username: root
  password: root
  hosts:
    - localhost
  port: 9042
  timeout: 10
  protocol: 3
  consistency: One
  keyspace: {{ .Values.envVars.cassandra.keyspace }}
{{- end }}
{{- if .Values.envVars.emqx }}
emqx:
  {{- $mqtt := .Values.envVars.emqx.mqtt | default dict }}
  mqtt:
    broker: localhost
    port: {{ default 11883 $mqtt.port }}
    insecure: {{ default true $mqtt.insecure }}
    username: root
    password: root
    client_id: {{ default "emqx_default_client" $mqtt.client_id }}
    write_timeout: 5
    reserved_session: {{ default false $mqtt.reserved_session }}
    {{- $http_api := $mqtt.http_api | default dict }}
    http_api:
      port: {{ default 8081 $http_api.port }}
      app_id: {{ default "admin" $http_api.app_id }}
      app_secret: {{ default "public" $http_api.app_secret }}
  group: {{ default "emqx_default" .Values.envVars.emqx.group }}
{{- end }}
{{- if .Values.envVars.sms }}
sms:
  ali:
    config:
      region_id: cn-hangzhou
      access_key: root
      access_secret: root
      mock: {{ .Values.envVars.sms.mock }}
    {{- if .Values.envVars.sms.message }}
    message: {{ include "common.tplvalues.render" (dict "value" .Values.envVars.sms.message "context" $) | nindent 6 }}
    {{- end }}
{{- end }}
{{- if .Values.envVars.es }}
es:
  addresses:
    - "http://localhost:9200"
  batchsize: {{ default 30 .Values.envVars.es.batchSize }}
  {{- if .Values.envVars.es.indexConfig }}
  index_config:
    shards: {{ default 5 .Values.envVars.es.indexConfig.shards }}
    replicas: {{ default 1 .Values.envVars.es.indexConfig.replicas }}
    refresh_interval: {{ default "1s" .Values.envVars.es.indexConfig.refreshInterval }}
  {{- end }}
{{- end }}
{{- end -}}
{{- end -}}