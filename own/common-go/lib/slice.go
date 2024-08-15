package lib

import (
	"fmt"
	"reflect"
	"strconv"

	"github.com/samber/lo"
	"golang.org/x/exp/constraints"
)

func ToNumberSlice[R constraints.Integer, I ~[]E, E constraints.Integer | ~string](arr I) []R {
	var ret []R

	for _, v := range arr {
		var i R

		rv := reflect.ValueOf(v)
		//nolint:exhaustive
		switch rv.Kind() {
		case reflect.String:
			it := reflect.TypeOf(i)
			switch it.Kind() {
			case reflect.Int, reflect.Int8, reflect.Int16, reflect.Int32, reflect.Int64:
				i64, _ := strconv.ParseInt(fmt.Sprintf("%v", v), 10, 64)
				i = R(i64)
			case reflect.Uint, reflect.Uint8, reflect.Uint16, reflect.Uint32, reflect.Uint64:
				ui64, _ := strconv.ParseUint(fmt.Sprintf("%v", v), 10, 64)
				i = R(ui64)
			case reflect.Float32, reflect.Float64:
				f64, _ := strconv.ParseFloat(fmt.Sprintf("%v", v), 64)
				i = R(f64)
			}
		case reflect.Int, reflect.Int8, reflect.Int16, reflect.Int32, reflect.Int64:
			i = R(rv.Int())
		case reflect.Uint, reflect.Uint8, reflect.Uint16, reflect.Uint32, reflect.Uint64:
			i = R(rv.Uint())
		case reflect.Float32, reflect.Float64:
			i = R(rv.Float())
		default:
			i = R(0)
		}

		ret = append(ret, i)
	}

	return ret
}

// ToStringSlice 转化为字符串数组
func ToStringSlice[T any](nums []T) []string {
	ret := make([]string, 0, len(nums))
	lo.ForEach(nums, func(x T, y int) {
		ret = append(ret, fmt.Sprintf("%v", x))
	})

	return ret
}
