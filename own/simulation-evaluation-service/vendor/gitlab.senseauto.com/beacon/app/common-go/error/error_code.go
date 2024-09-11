package error

// 自定义错误码为3+2+4模式
// 前3位为相应的http状态码
// 中间2位为服务编号
// 后四位为每个服务的自定义错误码

var (
	// Default 用于公共库
	Default = NewRegister(0)
	// User 用于用户服务
	User = NewRegister(1)
	// Admin 用于配置管理服务
	Admin = NewRegister(2)
	// Order 用于订单服务
	Order = NewRegister(3)
	// Device 用于设备管理服务
	Device = NewRegister(4)
	// Wrapper 用于设备管理服务
	Wrapper = NewRegister(5)
)

var (
	BadRequest         = Default.DefineError(400_00_0000, "Bad Request", MsgBadRequest)
	Unauthorized       = Default.DefineError(401_00_0000, "Unauthorized", MsgUnauthorized)
	Forbidden          = Default.DefineError(403_00_0000, "Forbidden", MsgForbidden)
	NotFound           = Default.DefineError(404_00_0000, "Not Found", MsgNotFound)
	MethodNotAllowed   = Default.DefineError(405_00_0000, "Method Not Allowed", MsgMethodNotAllowed)
	NotAcceptable      = Default.DefineError(406_00_0000, "Not Acceptable", MsgNotAcceptable)
	RequestTimeout     = Default.DefineError(408_00_0000, "Request Timeout", MsgRequestTimeout)
	Conflict           = Default.DefineError(409_00_0000, "Conflict", MsgConflict)
	PreconditionFailed = Default.DefineError(412_00_0000, "Precondition Failed", MsgPreconditionFailed)
	TooManyRequests    = Default.DefineError(429_00_0000, "Too Many Requests", MsgTooManyRequests)

	InternalServerError     = Default.DefineError(500_00_0000, "Internal Server Error", MsgInternalServerError)
	NotImplemented          = Default.DefineError(501_00_0000, "Not Implemented", MsgNotImplemented)
	BadGateway              = Default.DefineError(502_00_0000, "Bad Gateway", MsgBadGateway)
	ServiceUnavailable      = Default.DefineError(503_00_0000, "Service Unavailable", MsgServiceUnavailable)
	GatewayTimeout          = Default.DefineError(504_00_0000, "Gateway Timeout", MsgGatewayTimeout)
	HTTPVersionNotSupported = Default.DefineError(505_00_0000, "HTTP Version Not Supported", MsgHTTPVersionNotSupported)
	InsufficientStorage     = Default.DefineError(507_00_0000, "Insufficient Storage", MsgInsufficientStorage)
	BandwidthLimitExceeded  = Default.DefineError(509_00_0000, "Bandwidth Limit Exceeded", MsgBandwidthLimitExceeded)

	BadRequestOfInvalidNumber      = Default.DefineError(400_00_0001, "Invalid Number", MsgInvalidNumber)
	BadRequestOfInvalidString      = Default.DefineError(400_00_0002, "Invalid String", MsgInvalidString)
	BadRequestOfInvalidTimestamp   = Default.DefineError(400_00_0003, "Invalid Timestamp", MsgInvalidTimestamp)
	BadRequestOfInvalidTimeRange   = Default.DefineError(400_00_0004, "Invalid TimeRange", MsgInvalidTimeRange)
	BadRequestOfInvalidOffsetLimit = Default.DefineError(400_00_0005, "Invalid Offset and Limit", MsgInvalidOffsetLimit)
	BadRequestOfInvalidJSON        = Default.DefineError(400_00_0006, "Invalid JSON", MsgInvalidJSON)
	BadRequestOfInvalidMobile      = Default.DefineError(400_00_0007, "Invalid Mobile", MsgInvalidMobile)
	BadRequestOfInvalidEmail       = Default.DefineError(400_00_0008, "Invalid Email", MsgInvalidEmail)

	FailedToGenerateID = Default.DefineError(500_00_0001, "Failed to generate id", MsgFailedToGenerateID)
	ErrAccessMySQL     = Default.DefineError(500_00_0002, "Access MySQL Error", MsgErrAccessMySQL)
	ErrAccessRedis     = Default.DefineError(500_00_0003, "Access Redis Error", MsgErrAccessRedis)
	FailedGenJWT       = Default.DefineError(500_00_0004, "Failed To Generate Jwt", MsgFailedGenJWT)
	FailedParseJWT     = Default.DefineError(500_00_0005, "Failed To Parse Jwt", MsgFailedParseJWT)
)
