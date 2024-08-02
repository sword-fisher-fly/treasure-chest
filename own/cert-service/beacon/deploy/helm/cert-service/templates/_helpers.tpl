{{/* vim: set filetype=mustache: */}}

{{/*
Return the proper image name
*/}}
{{- define "cert-service.image" -}}
{{ include "common.images.image" (dict "imageRoot" .Values.image "global" .Values.global) }}
{{- end -}}

{{/*
Return the proper migration image name
*/}}
{{- define "cert-service.migration.image" -}}
{{- if .Values.migration.image -}}
{{ include "common.images.image" (dict "imageRoot" .Values.migration.image "global" .Values.global) }}
{{- else -}}
{{- include "cert-service.image" . -}}
{{- end -}}
{{- end -}}

{{/*
Return the proper image name (for the metrics image)
*/}}
{{- define "cert-service.metrics.image" -}}
{{ include "common.images.image" (dict "imageRoot" .Values.metrics.image "global" .Values.global) }}
{{- end -}}

{{/*
Return the proper Docker Image Registry Secret Names
*/}}
{{- define "cert-service.imagePullSecrets" -}}
{{- include "common.images.renderPullSecrets" (dict "images" (list .Values.image .Values.metrics.image) "context" $) -}}
{{- end -}}

{{/*
Return the proper Traefik Middleware Names
*/}}
{{- define "cert-service.ingressMiddlewares" -}}
{{ $middlewares := list }}
{{- if .Values.ingress.middlewares -}}
  {{- range $middleware := .Values.ingress.middlewares -}}
    {{- $middlewares = append $middlewares ( printf "%s-%s-%s@kubernetescrd" $.Release.Namespace ( lower $middleware.type ) ( include "common.names.fullname" $ ) ) -}}
  {{- end -}}
{{- end -}}
{{- if .Values.ingress.externalMiddlewares -}}
  {{- range $middleware := .Values.ingress.externalMiddlewares -}}
    {{- $middlewares = append $middlewares ( printf "%s-%s@kubernetescrd" ( default $.Release.Namespace $middleware.namespace ) $middleware.name ) -}}
  {{- end -}}
{{- end -}}
{{- printf "%s" ( join "," $middlewares ) -}}
{{- end -}}

{{/*
Return the proper Traefik Ingress Template Specs
{{ include "cert-service.ingress.specs"  (dict "replicas" $replicas "context" $) }}
*/}}
{{- define "cert-service.ingress.specs" -}}

{{- $context := .context }}
{{- $ingress := $context.Values.ingress -}}
{{- $ports := $context.Values.containerPorts -}}

{{- $fullName := include "common.names.fullname" $context -}}

{{- $replicas := 0 -}}
{{- if hasKey . "replicas" -}}
  {{- $replicas = .replicas | int -}}
{{- end -}}

rules:
  {{- $hosts := $ingress.hosts -}}
  {{- if not $hosts -}}
    {{- $hosts = list "" -}}
  {{- end -}}
  {{- range $host := $hosts }}
  - http:
      paths:
        {{- $pathPrefixs := list (printf "/%s" $fullName) -}}
        {{- range $i, $e := until $replicas -}}
          {{- $pathPrefixs = append $pathPrefixs (printf "/%s-%d" $fullName $i) -}}
        {{- end -}}

        {{- range $pathPrefix := $pathPrefixs }}

        {{- $paths := $ingress.paths -}}
        {{- if not $paths -}}
          {{- $paths = list (dict "path" "" "port" "http") -}}
        {{- end -}}
        {{- range $path := $paths }}
        {{- $args := (dict "pathType" (default "Prefix" $ingress.pathType) "path" (printf "%s%s" $pathPrefix $path.path)) }}
        - path: {{ include "cert-service.ingress.path-by-pathType" $args }}
          {{- if eq "true" (include "common.ingress.supportsPathType" $context) }}
          pathType: {{ $ingress.pathType }}
          {{- end }}
          backend: {{- include "common.ingress.backend" (dict "serviceName" (trimPrefix "/" $pathPrefix) "servicePort" (get $ports $path.port) "context" $context) | nindent 12 }}
        {{- end }}

        {{- end }}
    {{- if ne $host "" }}
    host: {{ $host }}
    {{- end }}
  {{- end }}

{{- end -}}

{{/*
Return the proper Traefik IngressRoute Template Specs
{{ include "cert-service.ingressRoute.specs"  (dict "replicas" $replicas "context" $) }}
*/}}
{{- define "cert-service.ingressRoute.specs" -}}

{{- $context := .context -}}
{{- $ingress := $context.Values.ingress -}}
{{- $ports := $context.Values.containerPorts -}}

{{- $fullName := include "common.names.fullname" $context -}}
{{- $releaseNS := $context.Release.Namespace -}}

{{- $replicas := 0 -}}
{{- if hasKey . "replicas" -}}
  {{- $replicas = .replicas | int -}}
{{- end -}}

entryPoints:
  {{- include "common.tplvalues.render" ( dict "value" $ingress.entryPoints "context" $context ) | nindent 2 }}
routes:
  {{- $pathPrefixs := list (printf "/%s" $fullName) -}}
  {{- range $i, $e := until $replicas -}}
    {{- $pathPrefixs = append $pathPrefixs (printf "/%s-%d" $fullName $i) -}}
  {{- end -}}

  {{- range $pathPrefix := $pathPrefixs }}

  {{- $paths := $ingress.paths -}}
  {{- if not $paths -}}
    {{- $paths = list (dict "path" "" "port" "http") -}}
  {{- end -}}
  {{- range $path := $paths }}
  - kind: Rule
    match: {{ include "cert-service.ingressRoute.rules"  (dict "path" (printf "%s%s" $pathPrefix $path.path) "context" $context) }}
    {{- if or $ingress.middlewares $ingress.externalMiddlewares}}
    middlewares:
    {{- if $ingress.middlewares }}
      {{- range $middleware := $ingress.middlewares }}
      - name: {{ $middleware.type | lower }}-{{ $fullName }}
        namespace: {{ $releaseNS }}
      {{- end }}
    {{- end }}
    {{- if $ingress.externalMiddlewares }}
      {{- range $middleware := $ingress.externalMiddlewares }}
      - name: {{ $middleware.name }}
        namespace: {{ default $releaseNS $middleware.namespace }}
      {{- end }}
    {{- end }}
    {{- end }}
    services:
      - kind: Service
        name: {{ trimPrefix "/" $pathPrefix }}
        namespace: {{ $releaseNS }}
        port: {{ get $ports (default "http" $path.port) }}
  {{- end }}

  {{- end -}}

{{- end -}}

{{/*
Return the proper Traefik IngressRoute Rules
{{ include "cert-service.ingressRoute.rules"  (dict "path" $path "context" $) }}
*/}}
{{- define "cert-service.ingressRoute.rules" -}}

{{- $context := .context -}}
{{- $ingress := $context.Values.ingress -}}

{{- $fullName := include "common.names.fullname" $context -}}
{{- $pathPrefix := printf "/%s" $fullName -}}
{{- $path := .path -}}

{{- $rules := list -}}

{{- if $ingress.hosts -}}
  {{- $hosts := list -}}
  {{- range $host := $ingress.hosts -}}
    {{- $hosts = append $hosts ( printf "Host(`%s`)" $host ) -}}
  {{- end -}}
  {{- if ne (len $hosts) 0 -}}
    {{- $rules = append $rules ( printf "(%s)" ( join " || " $hosts ) ) -}}
  {{- end -}}
{{- end -}}

{{- $args := (dict "pathType" (default "Prefix" $ingress.pathType) "path" $path) -}}
{{- $rules = append $rules (include "cert-service.ingressRoute.path-by-pathType" $args) -}}

{{- if $ingress.excludePaths -}}
  {{- range $exclude := $ingress.excludePaths -}}
    {{- $method := (printf "Method(`%s`)" $exclude.method) -}}
    {{- $args := (dict "pathType" (default "Exact" $exclude.pathType) "path" (printf "%s%s" $pathPrefix $exclude.path)) -}}
    {{- $path := (include "cert-service.ingressRoute.path-by-pathType" $args) -}}
    {{- $rules = append $rules ( printf "!(%s && %s)" $method $path ) -}}
  {{- end -}}
{{- end -}}

{{- printf "%s" ( join " && " $rules ) -}}

{{- end -}}

{{/*
Return the proper Traefik IngressRoute Path By PathType
{{ include "cert-service.ingressRoute.path-by-pathType"  (dict "pathType" $pathType "path" $path) }}
*/}}
{{- define "cert-service.ingressRoute.path-by-pathType" -}}

{{- if eq .pathType "Exact" -}}
  {{- printf "Path(`%s`)" .path -}}
{{- else -}}
  {{- printf "PathPrefix(`%s/`)" .path -}}
{{- end -}}

{{- end -}}

{{/*
Return the proper Traefik Ingress Path By PathType
{{ include "cert-service.ingress.path-by-pathType"  (dict "pathType" $pathType "path" $path) }}
*/}}
{{- define "cert-service.ingress.path-by-pathType" -}}

{{- if eq .pathType "Exact" -}}
  {{- printf "%s" .path -}}
{{- else -}}
  {{- printf "%s/" .path -}}
{{- end -}}

{{- end -}}

{{/*
Return replicas if deployKind is StatefulSet, else return zero
{{ include "cert-service.replicas.ifStatefulSet"  (dict "context" $) }}
*/}}
{{- define "cert-service.replicas.ifStatefulSet" -}}

{{- $context := .context -}}
{{- if eq $context.Values.deployKind "StatefulSet" -}}
  {{- $context.Values.replicaCount -}}
{{- else -}}
  {{- 0 -}}
{{- end -}}

{{- end -}}

{{/*
Return the proper Configmap Names
*/}}
{{- define "cert-service.configmap" -}}
{{- printf "%s-config" ( include "common.names.fullname" $ ) -}}
{{- end -}}