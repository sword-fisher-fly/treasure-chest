package error

import (
	"context"
	"fmt"
	"log"

	cmi18n "gitlab.senseauto.com/beacon/app/common-go/lib/i18n"
)

var (
	_errors = make(map[uint32]*Error)
)

func init() {
	cmi18n.InitI18nByFileBytes(map[string][]byte{
		"en.toml": []byte(enMessage),
		"zh.toml": []byte(zhMessage),
	})
}

func NewError(status int, code uint32, message string, msgID string) *Error {
	return &Error{status: status, code: code, message: message, msgID: msgID}
}

type Error struct {
	status  int
	code    uint32
	message string
	msgID   string
}

func (e *Error) Error() string {
	return e.message
}

func (e *Error) Status() int {
	return e.status
}

func (e *Error) Code() uint32 {
	return e.code
}

func (e *Error) Message() string {
	return e.message
}

func (e *Error) WithMessage(message string) *Error {
	if message != "" {
		message = fmt.Sprintf("%s: %s", e.message, message)
	}

	return &Error{status: e.status, code: e.code, message: message}
}

func (e *Error) WithMessageT(ctx context.Context, msgID string, args ...interface{}) *Error {
	message := cmi18n.T(ctx, e.msgID)

	input := cmi18n.T(ctx, msgID, args...)
	if input != "" {
		message = fmt.Sprintf("%s: %s", message, input)
	}

	return &Error{status: e.status, code: e.code, message: message}
}

func (e *Error) WithError(err error) *Error {
	message := e.message
	if err != nil {
		message = fmt.Sprintf("%s: %v", e.message, err)
	}

	return &Error{status: e.status, code: e.code, message: message}
}

func (e *Error) WithErrorT(ctx context.Context, err error) *Error {
	message := cmi18n.T(ctx, e.msgID)
	if err != nil {
		message = fmt.Sprintf("%s: %v", message, err)
	}

	return &Error{status: e.status, code: e.code, message: message}
}

type Register struct {
	serverCode uint32
}

func NewRegister(servCode uint32) *Register {
	if servCode >= 100 {
		log.Panicf("server error code must be less than 100 : %d", servCode)
	}

	return &Register{serverCode: servCode}
}

func (r *Register) DefineError(code uint32, defaultMsg string, msgIDs ...string) *Error {
	if xerror := r.GetError(code); xerror != nil {
		log.Panicf("error code %v already exists in  module %v", code, r.serverCode)
	}

	status, _, _, err := parseErrorCode(code)
	if err != nil {
		log.Panic(err)
	}

	msgID := ""
	if len(msgIDs) > 0 {
		msgID = msgIDs[0]
	}

	_errors[code] = NewError(status, code, defaultMsg, msgID)

	return _errors[code]
}

func (r *Register) GetError(code uint32) *Error {
	_, server, _, err := parseErrorCode(code)
	if err != nil {
		log.Panicf("Failed to parse error code %d : %v ", code, err)
	}

	if server != r.serverCode {
		log.Panicf("error code %v does not belong to module %v", code, r.serverCode)
	}

	return _errors[code]
}

func (r *Register) GetDefaultError(status int) *Error {
	errCode := uint32(status*1_00_0000) + r.serverCode*1_0000

	return r.GetError(errCode)
}

func parseErrorCode(code uint32) (int, uint32, uint32, error) {
	if code < 100_00_0000 || code >= 1000_00_0000 {
		return 0, 0, 0, fmt.Errorf("error code is out of range %d", code)
	}

	status := code / 1_00_0000
	server := (code % 1_00_0000) / 1_0000
	detail := code % 1_0000

	return int(status), server, detail, nil
}
