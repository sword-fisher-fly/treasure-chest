package pb

import (
	"google.golang.org/protobuf/encoding/protojson"
	"google.golang.org/protobuf/proto"
)

func Unmarshal(b []byte, m proto.Message) error {
	opts := protojson.UnmarshalOptions{AllowPartial: true, DiscardUnknown: true}
	return opts.Unmarshal(b, m)
}

func Marshal(m proto.Message) ([]byte, error) {
	return protojson.Marshal(m)
}
