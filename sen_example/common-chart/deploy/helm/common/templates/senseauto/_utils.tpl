{{/*
Return the proper Configmap Name
{{ include "common.senseauto.configmaps.name" $ }}
*/}}
{{- define "common.senseauto.configmaps.name" -}}
{{- printf "%s-config" ( include "common.names.fullname" $ ) -}}
{{- end -}}

{{/*
Return replicas if deployKind is StatefulSet, else return zero
{{ include "common.senseauto.statefulsets.replicas"  $ }}
*/}}
{{- define "common.senseauto.statefulsets.replicas" -}}
{{- if eq (default "Deployment" .Values.deployKind) "StatefulSet" -}}{{- .Values.replicaCount -}}{{- else -}}{{- 0 -}}{{- end -}}
{{- end -}}