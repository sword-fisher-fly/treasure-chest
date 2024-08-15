package constant

const (
	// TraceIDHeader 这个是http中用于传递trace_id的头部字段名
	// 注意header名称一定要首字母大写，其他都小写
	TraceIDHeader     = "X-Sensetime-Trace-Id"
	TenantIDHeader    = "X-Sensetime-Tenant-Id"
	SwitchTokenHeader = "X-Sensetime-Switch-Token" //nolint:gosec
	ClientIDHeader    = "X-Sensetime-Sso-Client-Id"

	WebsocketProtocolHeader = "Sec-Websocket-Protocol"
	AuthorizationHeader     = "Authorization"
	UserInfoHeader          = "X-Auth-User-Info"
	MethodHeader            = "X-Auth-Method"
	AcceptLanguage          = "GrpcGateway-Accept-Language"
	ContentTypeHeader       = "Content-Type"

	ForwardedHeaderPrefix = "X-Forwarded-"
)
