package error

import (
	"net/http"
	"sync"

	"google.golang.org/grpc/codes"
	"google.golang.org/grpc/status"
)

type RPCCodeMapper struct {
	status2code map[int]codes.Code
	code2status map[codes.Code]int
}

func (m *RPCCodeMapper) Register(status int, code codes.Code) {
	m.status2code[status] = code
	m.code2status[code] = status
}

func (m *RPCCodeMapper) GetGRPCCode(httpStatus int) codes.Code {
	code, ok := m.status2code[httpStatus]
	if ok {
		return code
	}

	return codes.Internal
}

func (m *RPCCodeMapper) GetHTTPStatus(code codes.Code) int {
	status, ok := m.code2status[code]
	if ok {
		return status
	}

	return http.StatusInternalServerError
}

var mapperInstance *RPCCodeMapper
var once sync.Once

func GetRPCCodeMapper() *RPCCodeMapper {
	once.Do(func() {
		if mapperInstance == nil {
			mapperInstance = &RPCCodeMapper{}
			mapperInstance.status2code = make(map[int]codes.Code)
			mapperInstance.code2status = make(map[codes.Code]int)

			mapperInstance.Register(http.StatusOK, codes.OK)
			mapperInstance.Register(http.StatusRequestTimeout, codes.Canceled)
			mapperInstance.Register(http.StatusBadRequest, codes.InvalidArgument)
			mapperInstance.Register(http.StatusGatewayTimeout, codes.DeadlineExceeded)
			mapperInstance.Register(http.StatusNotFound, codes.NotFound)
			mapperInstance.Register(http.StatusConflict, codes.AlreadyExists)
			mapperInstance.Register(http.StatusForbidden, codes.PermissionDenied)
			mapperInstance.Register(http.StatusUnauthorized, codes.Unauthenticated)
			mapperInstance.Register(http.StatusTooManyRequests, codes.ResourceExhausted)
			mapperInstance.Register(http.StatusPreconditionFailed, codes.FailedPrecondition)
			mapperInstance.Register(http.StatusNotImplemented, codes.Unimplemented)
			mapperInstance.Register(http.StatusInternalServerError, codes.Internal)
			mapperInstance.Register(http.StatusServiceUnavailable, codes.Unavailable)
		}
	})

	return mapperInstance
}

func ToStatusError(xerror *Error) error {
	rpcCode := GetRPCCodeMapper().GetGRPCCode(xerror.status)
	st := status.New(rpcCode, xerror.message)

	ds, err := st.WithDetails(&WrapError{Code: int32(xerror.code), Status: int32(xerror.status)})
	if err != nil {
		return st.Err()
	}

	return ds.Err()
}

// FromStatusError 从grpc.statusError转换为Error
// 如果不能转为Error，则返回nil，注意返回nil只是表示不能转为目标
func FromStatusError(err error) *Error {
	st := status.Convert(err)
	for _, detail := range st.Details() {
		if t, ok := detail.(*WrapError); ok {
			return &Error{code: uint32(t.GetCode()), status: int(t.GetStatus()), message: st.Message()}
		}
	}

	return nil
}
