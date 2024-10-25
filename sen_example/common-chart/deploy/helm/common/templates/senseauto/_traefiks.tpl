{{/*
Return Traefik Middleware Names to a string
{{ include "common.senseauto.traefik.ingressMiddlewares" $ }}
*/}}
{{- define "common.senseauto.traefik.ingressMiddlewares" -}}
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
{{- if $middlewares }}
traefik.ingress.kubernetes.io/router.middlewares: {{ printf "%s" ( join "," $middlewares ) }}
{{- end }}
{{- end -}}

{{/*
Return the proper Traefik Ingress Template Specs
{{ include "common.senseauto.traefik.ingress.specs"  (dict "replicas" $replicas "context" $) }}
*/}}
{{- define "common.senseauto.traefik.ingress.specs" -}}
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
          {{- $paths = list (dict "path" "" "pathType" $ingress.pathType "port" "http") -}}
        {{- end -}}
        {{- range $path := $paths }}
        {{- $args := (dict "pathType" (default "Prefix" $path.pathType) "path" (printf "%s%s%s" (default "" $ingress.extraPrefix) $pathPrefix $path.path) "justRoot" $ingress.justRoot) }}
        - path: {{ include "common.senseauto.traefik.ingress.path-by-pathType" $args }}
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
{{ include "common.senseauto.traefik.ingressRoute.specs"  (dict "replicas" $replicas "context" $) }}
*/}}
{{- define "common.senseauto.traefik.ingressRoute.specs" -}}
{{- $context := .context -}}
{{- $ingress := $context.Values.ingress -}}
{{- $ports := $context.Values.containerPorts -}}

{{- $fullName := include "common.names.fullname" $context -}}
{{- $releaseNS := include "common.names.namespace" $context -}}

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
    {{- $paths = list (dict "path" "" "pathType" $ingress.pathType "port" "http") -}}
  {{- end -}}
  {{- range $path := $paths }}
  - kind: Rule
    match: {{ include "common.senseauto.traefik.ingressRoute.rules"  (dict "path" (printf "%s%s%s" (default "" $ingress.extraPrefix) $pathPrefix $path.path) "pathType" $path.pathType  "context" $context) }}
    {{- $middlewares := $ingress.middlewares -}}
    {{- if $path.middlewares -}}
    {{- if $path.middlewares.notInherit -}}
    {{- $middlewares = $path.middlewares.items -}}
    {{- end -}}
    {{- end -}}

    {{- $externalMiddlewares := $ingress.externalMiddlewares -}}
    {{- if $path.externalMiddlewares -}}
    {{- if $path.externalMiddlewares.notInherit -}}
    {{- $externalMiddlewares = $path.externalMiddlewares.items -}}
    {{- end -}}
    {{- end -}}

    {{- if or $middlewares $externalMiddlewares }}
    middlewares:
    {{- if $middlewares }}
      {{- range $middleware := $middlewares }}
      - name: {{ $middleware.type | lower }}-{{ $fullName }}
        namespace: {{ $releaseNS }}
      {{- end }}
    {{- end }}
    {{- if $externalMiddlewares }}
      {{- range $middleware := $externalMiddlewares }}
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
{{ include "common.senseauto.traefik.ingressRoute.rules"  (dict "path" $path "pathType" $pathType "context" $) }}
*/}}
{{- define "common.senseauto.traefik.ingressRoute.rules" -}}
{{- $context := .context -}}
{{- $ingress := $context.Values.ingress -}}

{{- $fullName := include "common.names.fullname" $context -}}
{{- $pathPrefix := printf "/%s" $fullName -}}
{{- $path := .path -}}
{{- $pathType := .pathType -}}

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

{{- $args := (dict "pathType" (default "Prefix" $pathType) "path" $path "justRoot" $ingress.justRoot) -}}
{{- $rules = append $rules (include "common.senseauto.traefik.ingressRoute.path-by-pathType" $args) -}}

{{- if $ingress.excludePaths -}}
  {{- range $exclude := $ingress.excludePaths -}}
    {{- $method := (printf "Method(`%s`)" $exclude.method) -}}
    {{- $args := (dict "pathType" (default "Exact" $exclude.pathType) "path" (printf "%s%s" $pathPrefix $exclude.path) "justRoot" $ingress.justRoot) -}}
    {{- $path := (include "common.senseauto.traefik.ingressRoute.path-by-pathType" $args) -}}
    {{- $rules = append $rules ( printf "!(%s && %s)" $method $path ) -}}
  {{- end -}}
{{- end -}}

{{- printf "%s" ( join " && " $rules ) -}}
{{- end -}}

{{/*
Return the proper Traefik IngressRoute Path By PathType
{{ include "common.senseauto.traefik.ingressRoute.path-by-pathType"  (dict "pathType" $pathType "path" $path "justRoot" $justRoot) }}
*/}}
{{- define "common.senseauto.traefik.ingressRoute.path-by-pathType" -}}
{{- $path := .path -}}
{{- if .justRoot -}}
{{- $path = "" -}}
{{- end -}}
{{- if eq .pathType "Exact" -}}
  {{- printf "Path(`%s`)" $path -}}
{{- else -}}
  {{- printf "PathPrefix(`%s/`)" $path -}}
{{- end -}}
{{- end -}}

{{/*
Return the proper Traefik Ingress Path By PathType
{{ include "common.senseauto.traefik.ingress.path-by-pathType"  (dict "pathType" $pathType "path" $path "justRoot" $justRoot) }}
*/}}
{{- define "common.senseauto.traefik.ingress.path-by-pathType" -}}
{{- $path := .path -}}
{{- if .justRoot -}}
{{- $path = "" -}}
{{- end -}}
{{- if eq .pathType "Exact" -}}
  {{- printf "%s" $path -}}
{{- else -}}
  {{- printf "%s/" $path -}}
{{- end -}}
{{- end -}}