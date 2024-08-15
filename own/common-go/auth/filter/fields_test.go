package filter

import (
	"encoding/json"
	"fmt"
	"testing"

	"github.com/DATA-DOG/go-sqlmock"
	"github.com/samber/lo"
	"github.com/stretchr/testify/require"
	"gorm.io/driver/mysql"
	"gorm.io/gorm"
)

func TestUInt64Field_Merge(t *testing.T) {
	ptr := func(v uint64) *uint64 {
		return &v
	}

	ptrArr := func(v []uint64) *[]uint64 {
		return &v
	}

	tests := []struct {
		base   *UInt64Field
		in     *UInt64Field
		hasErr bool
	}{
		{
			base:   &UInt64Field{Eq: ptr(3)},
			in:     &UInt64Field{Eq: ptr(2)},
			hasErr: true,
		},
		{
			base:   &UInt64Field{Neq: ptr(3), In: ptrArr([]uint64{1, 2})},
			in:     &UInt64Field{Neq: ptr(2)},
			hasErr: false,
		},
		{
			base:   &UInt64Field{Gt: ptr(10), Lt: ptr(20)},
			in:     &UInt64Field{Lte: ptr(16)},
			hasErr: false,
		},
		{
			base:   &UInt64Field{NotIn: ptrArr([]uint64{1, 2})},
			in:     &UInt64Field{Neq: ptr(5)},
			hasErr: false,
		},
		{
			base:   &UInt64Field{In: ptrArr([]uint64{1, 2})},
			in:     &UInt64Field{In: ptrArr([]uint64{1})},
			hasErr: false,
		},
	}

	for _, e := range tests {
		err := e.in.Merge(e.base)
		if err != nil {
			t.Log(err)
		}

		bs, _ := json.Marshal(e.in)
		t.Log(string(bs))

		require.Equal(t, e.hasErr, err != nil)
	}
}

func TestStringField_Merge(t *testing.T) {
	ptr := func(v string) *string {
		return &v
	}

	ptrArr := func(v []string) *[]string {
		return &v
	}

	tests := []struct {
		base   *StringField
		in     *StringField
		hasErr bool
	}{
		{
			base:   &StringField{Eq: ptr("a")},
			in:     &StringField{Eq: ptr("b")},
			hasErr: true,
		},
		{
			base:   &StringField{Neq: ptr("a"), In: ptrArr([]string{"c", "b"})},
			in:     &StringField{Neq: ptr("b")},
			hasErr: false,
		},
		{
			base:   &StringField{Prefix: ptr("a")},
			in:     &StringField{Eq: ptr("abc")},
			hasErr: false,
		},
		{
			base:   &StringField{Prefix: ptr("a")},
			in:     &StringField{Eq: ptr("bc")},
			hasErr: true,
		},
		{
			base:   &StringField{Prefix: ptr("a"), Suffix: ptr("abc")},
			in:     &StringField{Prefix: ptr("abc"), Suffix: ptr("c")},
			hasErr: false,
		},
		{
			base:   &StringField{PrefixIn: ptrArr([]string{"c", "b"})},
			in:     &StringField{PrefixIn: ptrArr([]string{"c", "b"})},
			hasErr: false,
		},
	}

	for _, e := range tests {
		err := e.in.Merge(e.base)
		if err != nil {
			t.Log(err)
		}

		bs, _ := json.Marshal(e.in)
		t.Log(string(bs))

		require.Equal(t, e.hasErr, err != nil)
	}
}

func TestBaseField_IsEmpty(t *testing.T) {
	var i32 *Int32Field

	require.Equal(t, true, i32.IsEmpty(i32.GetEq()))
	require.Equal(t, true, i32.IsEmpty())

	i32 = &Int32Field{Eq: nil}
	require.Equal(t, true, i32.IsEmpty(i32.GetEq()))
	require.Equal(t, true, i32.IsEmpty())

	i32 = &Int32Field{Eq: lo.ToPtr[int32](0)}
	require.Equal(t, true, i32.IsEmpty(i32.GetEq()))
	require.Equal(t, true, i32.IsEmpty())

	i32 = &Int32Field{Eq: lo.ToPtr[int32](1)}
	require.Equal(t, false, i32.IsEmpty(i32.GetEq()))
	require.Equal(t, true, i32.IsEmpty(i32.GetNeq()))
	require.Equal(t, false, i32.IsEmpty())

	var str *StringField

	require.Equal(t, true, str.IsEmpty(str.GetEq()))
	require.Equal(t, true, str.IsEmpty())

	str = &StringField{Eq: nil}
	require.Equal(t, true, str.IsEmpty(str.GetEq()))
	require.Equal(t, true, str.IsEmpty())

	str = &StringField{Eq: lo.ToPtr[string]("")}
	require.Equal(t, true, str.IsEmpty(str.GetEq()))
	require.Equal(t, true, str.IsEmpty())

	str = &StringField{Eq: lo.ToPtr[string]("aa")}
	require.Equal(t, false, str.IsEmpty(str.GetEq()))
	require.Equal(t, false, str.IsEmpty())
}

func TestStringField_ToQL(t *testing.T) {
	sqlDB, _, err := sqlmock.New()
	require.NoError(t, err)

	db, err := gorm.Open(mysql.New(mysql.Config{Conn: sqlDB, SkipInitializeWithVersion: true}), &gorm.Config{})
	require.NoError(t, err)

	ptr := func(v string) *string {
		return &v
	}

	ptrArr := func(v []string) *[]string {
		return &v
	}

	f := &StringField{
		PrefixIn: ptrArr([]string{"c", "b"}),
		Suffix:   ptr("aa"),
		SuffixIn: ptrArr([]string{"aa", "bb"}),
		InfixIn:  ptrArr([]string{"cc", "dd"}),
	}

	err = f.Merge(&StringField{})
	require.NoError(t, err)

	tx := f.ToAndWhere(db, "test")
	tx.Statement.Build("WHERE")
	fmt.Println(tx.Dialector.Explain(tx.Statement.SQL.String(), tx.Statement.Vars...))
}
