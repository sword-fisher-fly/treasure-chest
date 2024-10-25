{{/*
Return the proper image name
{{ include "common.senseauto.images.image" $ }}
*/}}
{{- define "common.senseauto.images.image" -}}
{{- include "common.images.image" (dict "imageRoot" .Values.image "global" .Values.global) -}}
{{- end -}}

{{/*
Return the proper migration image name
{{ include "common.senseauto.images.migration.image" $ }}
*/}}
{{- define "common.senseauto.images.migration.image" -}}
{{- if .Values.migration.image -}}
{{- include "common.images.image" (dict "imageRoot" .Values.migration.image "global" .Values.global) -}}
{{- else -}}
{{- include "common.senseauto.images.image" . -}}
{{- end -}}
{{- end -}}

{{/*
Return the proper image name (for the metrics image)
{{ include "common.senseauto.images.metrics.image" $ }}
*/}}
{{- define "common.senseauto.images.metrics.image" -}}
{{- include "common.images.image" (dict "imageRoot" .Values.metrics.image "global" .Values.global) -}}
{{- end -}}

{{/*
Return the proper Docker Image Registry Secret Names
{{ include "common.senseauto.images.imagePullSecrets" $ }}
*/}}
{{- define "common.senseauto.images.imagePullSecrets" -}}
{{- include "common.images.renderPullSecrets" (dict "images" (list .Values.image .Values.metrics.image) "context" $) -}}
{{- end -}}