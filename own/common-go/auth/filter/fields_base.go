package filter

import (
	"reflect"
	"strings"

	"github.com/iancoleman/strcase"
	"gorm.io/gorm"
)

type Field interface {
	SetName(name string)
	Unmarshal(op string, value interface{}) error
	ToAndWhere(tx *gorm.DB, cols ...string) *gorm.DB
	ToOrWhere(tx *gorm.DB, cols ...string) *gorm.DB
	Merge(baseline Field) error
}

type baseField struct {
	name string
}

func (f *baseField) SetName(name string) {
	f.name = name
}

func (f *baseField) isEmpty(attr interface{}) bool {
	ptrAttrValue := reflect.ValueOf(attr)
	if ptrAttrValue.Kind() != reflect.Ptr {
		panic("must be a pointer")
	}

	if ptrAttrValue.IsNil() {
		return true
	}

	attrValue := ptrAttrValue.Elem()

	return attrValue.IsZero()
}

func (f *baseField) isNull(attr interface{}) bool {
	ptrAttrValue := reflect.ValueOf(attr)
	if ptrAttrValue.Kind() != reflect.Ptr {
		panic("must be a pointer")
	}

	if ptrAttrValue.IsNil() {
		return true
	}

	attrValue := ptrAttrValue.Elem()
	attrType := attrValue.Type()

	if attrType.Kind() == reflect.Slice {
		return attrValue.Len() == 0
	}

	return false
}

func (f *baseField) setDefault(attr interface{}, v interface{}) {
	ptrAttrValue := reflect.ValueOf(attr)
	if ptrAttrValue.Kind() != reflect.Ptr {
		panic("must be a pointer")
	}

	if ptrAttrValue.Elem().IsNil() {
		ptrAttrValue.Elem().Set(reflect.ValueOf(v))
	}
}

func setFieldByTag(f interface{}, tag string, v interface{}) {
	ptrFieldValue := reflect.ValueOf(f)
	fieldValue := reflect.Indirect(ptrFieldValue)
	fieldType := fieldValue.Type()

	for i := 0; i < fieldType.NumField(); i++ {
		fInfo := fieldType.Field(i)
		jsonTag := fInfo.Tag.Get("json")

		jsonName := strings.Split(jsonTag, ",")[0]
		if jsonName == "" {
			jsonName = strcase.ToSnake(fInfo.Name)
		}

		if strings.EqualFold(jsonName, tag) {
			fieldValue.Field(i).Set(reflect.ValueOf(v))
			return
		}
	}
}
