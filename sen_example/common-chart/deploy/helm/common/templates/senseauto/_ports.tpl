{{/*
Return the proper ports for deployment/statefulset
{{ include "common.senseauto.ports.container" (dict "selectContainerPorts" $selectContainerPorts "context" $) }}
*/}}
{{- define "common.senseauto.ports.container"  -}}
{{- $context := .context -}}
{{- $selectContainerPorts := .selectContainerPorts -}}

{{- $selectEnabled := false -}}
{{- if $selectContainerPorts -}}
{{- $selectEnabled = $selectContainerPorts.enabled -}}
{{- end -}}

{{- $selectPorts := list -}}
{{- if $selectEnabled -}}
{{- $selectPorts = $selectContainerPorts.ports -}}
{{- end -}}

{{- if $context.Values.containerPorts }}
{{- if $context.Values.containerPorts.http }}
{{- if or (not $selectEnabled) (and $selectEnabled (has "http" $selectPorts)) }}
- name: http
  containerPort: {{ $context.Values.containerPorts.http }}
  protocol: TCP
{{- end }}
{{- end }}
{{- if $context.Values.containerPorts.grpc }}
{{- if or (not $selectEnabled) (and $selectEnabled (has "grpc" $selectPorts)) }}
- name: grpc
  containerPort: {{ $context.Values.containerPorts.grpc }}
  protocol: TCP
{{- end }}
{{- end }}
{{- if $context.Values.containerPorts.rtsp }}
{{- if or (not $selectEnabled) (and $selectEnabled (has "rtsp" $selectPorts)) }}
- name: rtsp
  containerPort: {{ $context.Values.containerPorts.rtsp }}
  protocol: TCP
{{- end }}
{{- end }}
{{- if $context.Values.containerPorts.rtsps }}
{{- if or (not $selectEnabled) (and $selectEnabled (has "rtsps" $selectPorts)) }}
- name: rtsps
  containerPort: {{ $context.Values.containerPorts.rtsps }}
  protocol: TCP
{{- end }}
{{- end }}
{{- if $context.Values.containerPorts.ws }}
{{- if or (not $selectEnabled) (and $selectEnabled (has "ws" $selectPorts)) }}
- name: ws
  containerPort: {{ $context.Values.containerPorts.ws }}
  protocol: TCP
{{- end }}
{{- end }}
{{- if $context.Values.containerPorts.udp }}
{{- if or (not $selectEnabled) (and $selectEnabled (has "udp" $selectPorts)) }}
- name: udp
  containerPort: {{ $context.Values.containerPorts.udp }}
  protocol: UDP
{{- end }}
{{- end }}
{{- if $context.Values.containerPorts.cert }}
{{- if or (not $selectEnabled) (and $selectEnabled (has "cert" $selectPorts)) }}
- name: cert
  containerPort: {{ $context.Values.containerPorts.cert }}
  protocol: TCP
{{- end }}
{{- end }}
{{- if $context.Values.containerPorts.ocsp }}
{{- if or (not $selectEnabled) (and $selectEnabled (has "ocsp" $selectPorts)) }}
- name: ocsp
  containerPort: {{ $context.Values.containerPorts.ocsp }}
  protocol: TCP
{{- end }}
{{- end }}
{{- end }}
{{- end -}}

{{/*
Return the proper ports for service
{{ include "common.senseauto.ports.service" $ }}
*/}}
{{- define "common.senseauto.ports.service" -}}
{{- if .Values.containerPorts -}}
{{- if .Values.containerPorts.http }}
- name: http
  port: {{ .Values.containerPorts.http }}
  protocol: TCP
  targetPort: http
{{- end -}}
{{- if .Values.containerPorts.grpc }}
- name: grpc
  port: {{ .Values.containerPorts.grpc }}
  protocol: TCP
  targetPort: grpc
{{- end -}}
{{- if .Values.containerPorts.rtsp }}
- name: rtsp
  port: {{ .Values.containerPorts.rtsp }}
  protocol: TCP
  targetPort: rtsp
{{- end -}}
{{- if .Values.containerPorts.rtsps }}
- name: rtsps
  port: {{ .Values.containerPorts.rtsps }}
  protocol: TCP
  targetPort: rtsps
{{- end -}}
{{- if .Values.containerPorts.ws }}
- name: ws
  port: {{ .Values.containerPorts.ws }}
  protocol: TCP
  targetPort: ws
{{- end -}}
{{- if .Values.containerPorts.udp }}
- name: udp
  port: {{ .Values.containerPorts.udp }}
  protocol: UDP
  targetPort: udp
{{- end -}}
{{- if .Values.containerPorts.cert }}
- name: cert
  port: {{ .Values.containerPorts.cert }}
  protocol: TCP
  targetPort: cert
{{- end }}
{{- if .Values.containerPorts.ocsp }}
- name: ocsp
  port: {{ .Values.containerPorts.ocsp }}
  protocol: TCP
  targetPort: ocsp
{{- end }}
{{- end -}}
{{- end -}}