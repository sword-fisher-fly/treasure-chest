package pb

import (
	"google.golang.org/protobuf/types/known/wrapperspb"
)

func ParseStrPB(v *wrapperspb.StringValue) *string {
	if v == nil {
		return nil
	}

	return &v.Value
}

func FormatStrPtr(v *string) *wrapperspb.StringValue {
	if v == nil {
		return nil
	}

	return &wrapperspb.StringValue{Value: *v}
}

func ParseInt32PB(v *wrapperspb.Int32Value) *int32 {
	if v == nil {
		return nil
	}

	return &v.Value
}

func FormatInt32Ptr(v *int32) *wrapperspb.Int32Value {
	if v == nil {
		return nil
	}

	return &wrapperspb.Int32Value{Value: *v}
}

func ParseUInt32PB(v *wrapperspb.UInt32Value) *uint32 {
	if v == nil {
		return nil
	}

	return &v.Value
}

func FormatUInt32Ptr(v *uint32) *wrapperspb.UInt32Value {
	if v == nil {
		return nil
	}

	return &wrapperspb.UInt32Value{Value: *v}
}

func ParseInt64PB(v *wrapperspb.Int64Value) *int64 {
	if v == nil {
		return nil
	}

	return &v.Value
}

func FormatInt64Ptr(v *int64) *wrapperspb.Int64Value {
	if v == nil {
		return nil
	}

	return &wrapperspb.Int64Value{Value: *v}
}

func ParseUInt64PB(v *wrapperspb.UInt64Value) *uint64 {
	if v == nil {
		return nil
	}

	return &v.Value
}

func FormatUInt64Ptr(v *uint64) *wrapperspb.UInt64Value {
	if v == nil {
		return nil
	}

	return &wrapperspb.UInt64Value{Value: *v}
}

func ParseFloat64PB(v *wrapperspb.DoubleValue) *float64 {
	if v == nil {
		return nil
	}

	return &v.Value
}

func FormatFloat64Ptr(v *float64) *wrapperspb.DoubleValue {
	if v == nil {
		return nil
	}

	return &wrapperspb.DoubleValue{Value: *v}
}
