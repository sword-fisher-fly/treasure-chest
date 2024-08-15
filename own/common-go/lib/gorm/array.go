package gorm

import (
	"database/sql/driver"
	"encoding/json"
)

// Array 列表
type Array[T any] []T

// Scan 解码json字符串
func (o *Array[T]) Scan(val interface{}) error {
	b, _ := val.([]byte)
	return json.Unmarshal(b, o)
}

// Value 编码json
func (o Array[T]) Value() (value driver.Value, err error) {
	return json.Marshal(o)
}
