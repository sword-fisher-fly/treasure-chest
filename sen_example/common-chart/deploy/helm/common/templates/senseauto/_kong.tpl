{{/*
Return Kong Annotations
{{ include "common.senseauto.kong.ingressMiddlewares" $ }}
*/}}
{{- define "common.senseauto.kong.ingressMiddlewares" -}}
{{- $plugins := "api-log,api-block" -}}
kubernetes.io/ingress.class: "kong-openapi"
configuration.konghq.com: https-strict-true
{{- if .Values.ingress.middlewares }}
plugins.konghq.com: {{ include "common.senseauto.kong.ingress.plugins" (dict "plugins" $plugins "context" $) }}
{{- else }}
plugins.konghq.com: {{ print $plugins }}
{{- end }}
{{- end -}}

{{- define "common.senseauto.kong.ingress.plugin.enable" -}}
{{- $enable := "false" -}}
{{- $enable = include "common.senseauto.kong.ingress.plugin.stripPrefix.enable" . -}}
{{- if eq $enable "false" }}
    {{- $enable = include "common.senseauto.kong.ingress.plugin.forwardAuth.enable" . -}}
{{- end -}}
{{- print $enable }}
{{- end -}}

{{- define "common.senseauto.kong.ingress.plugin.stripPrefix.enable" -}}
{{- $enable := "false" -}}
{{- range $middleware := .Values.ingress.middlewares }}
  {{- if eq $middleware.type "stripPrefix" }}
    {{- $enable = "true" }}
  {{- end -}}
{{- end -}}
{{- print $enable }}
{{- end -}}

{{- define "common.senseauto.kong.ingress.plugin.forwardAuth.enable" -}}
{{- $enable := "false" -}}
{{- range $middleware := .Values.ingress.middlewares }}
  {{- if eq $middleware.type "forwardAuth" }}
    {{- $enable = "true" }}
  {{- end -}}
{{- end -}}
{{- print $enable }}
{{- end -}}


{{- define "common.senseauto.kong.ingress.plugins" -}}
{{- $context := .context }}
{{- $plugins := .plugins }}
{{- $fullName := include "common.names.fullname" $context -}}
{{- if eq (include "common.senseauto.kong.ingress.plugin.enable" $context) "true"  }}
  {{- $plugins = printf "%s,%s-forward-auth-strip-prefix" $plugins $fullName }}
{{- end }}
{{- print $plugins }}
{{- end -}}

{{/*
Return the proper Kong Ingress Template Specs
{{ include "common.senseauto.kong.ingress.specs"  (dict "replicas" $replicas "context" $) }}
*/}}
{{- define "common.senseauto.kong.ingress.specs" -}}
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
        {{- $pathType := (default (default "Prefix" $ingress.pathType) $path.pathType) -}}
        {{- $args := (dict "pathType" $pathType "path" (printf "%s%s%s" (default "" $ingress.extraPrefix) $pathPrefix $path.path) "justRoot" $ingress.justRoot) }}
        - path: {{ include "common.senseauto.kong.ingress.path-by-pathType" $args }}
          {{- if eq "true" (include "common.ingress.supportsPathType" $context) }}
          pathType: {{ $pathType }}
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
Return the proper Kong Ingress Path By PathType
{{ include "common.senseauto.kong.ingress.path-by-pathType"  (dict "pathType" $pathType "path" $path "justRoot" $justRoot) }}
*/}}
{{- define "common.senseauto.kong.ingress.path-by-pathType" -}}
{{- $path := .path -}}
{{- if .justRoot -}}
{{- $path = "" -}}
{{- end -}}
{{- if eq .pathType "Exact" -}}
  {{- printf "%s" $path -}}
{{- else -}}
  {{- printf "%s" $path -}}
{{- end -}}
{{- end -}}

