{{/*
Return components enviroment variables
{{ include "common.senseauto.containers.sidecar" (dict "container" $container "context" $) }}
*/}}
{{- define "common.senseauto.containers.sidecar" -}}
{{- $container := .container -}}
{{- $context := .context -}}
- name: {{ $container.name }}
  image: {{ default (include "common.senseauto.images.image" $context) $container.image }}
  imagePullPolicy: {{ default $context.Values.image.pullPolicy $container.imagePullPolicy | quote }}
  {{- if $context.Values.containerSecurityContext.enabled }}
  securityContext: {{- omit $context.Values.containerSecurityContext "enabled" | toYaml | nindent 4 }}
  {{- end }}
  {{- if $container.command }}
  command: {{- include "common.tplvalues.render" (dict "value" $container.command "context" $context) | nindent 4 }}
  {{- end }}
  {{- if $container.args }}
  args: {{- include "common.tplvalues.render" (dict "value" $container.args "context" $context) | nindent 4 }}
  {{- end }}
  env:
    - name: POD_IP
      valueFrom:
        fieldRef:
          fieldPath: status.podIP
    - name: POD_NAME
      valueFrom:
        fieldRef:
          fieldPath: metadata.name
    {{- include "common.senseauto.components.envVars" $context | indent 4 }}
    {{- if $container.extraEnvVars }}
    {{- include "common.tplvalues.render" (dict "value" $container.extraEnvVars "context" $context) | nindent 4 }}
    {{- end }}
  volumeMounts:
    - name: conf-files
      mountPath: {{ default (default "/root/conf/" $context.Values.defaultConfigPath) $container.defaultConfigPath }}
    {{- if $container.extraVolumeMounts }}
    {{- include "common.tplvalues.render" (dict "value" $container.extraVolumeMounts "context" $context) | nindent 4 }}
    {{- end }}
  ports: {{ include "common.senseauto.ports.container" (dict "selectContainerPorts" $container.selectContainerPorts "context" $context) | indent 4 }}
  {{- if $container.livenessProbe }}
  {{- if $container.livenessProbe.enabled }}
  livenessProbe: {{- include "common.tplvalues.render" (dict "value" (omit $container.livenessProbe "enabled") "context" $context) | nindent 4 }}
  {{- else if $container.customLivenessProbe }}
  livenessProbe: {{- include "common.tplvalues.render" (dict "value" $container.customLivenessProbe "context" $context) | nindent 4 }}
  {{- end }}
  {{- end }}
  {{- if $container.readinessProbe }}
  {{- if $container.readinessProbe.enabled }}
  readinessProbe: {{- include "common.tplvalues.render" (dict "value" (omit $container.readinessProbe "enabled") "context" $context) | nindent 4 }}
  {{- else if $container.customReadinessProbe }}
  readinessProbe: {{- include "common.tplvalues.render" (dict "value" $container.customReadinessProbe "context" $context) | nindent 4 }}
  {{- end }}
  {{- end }}
  {{- if $container.resources }}
  resources: {{- toYaml $container.resources | nindent 4 }}
  {{- end }}
{{- end -}}