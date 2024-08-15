package filter

import (
	"encoding/json"
	"fmt"

	"github.com/samber/lo"
	"gorm.io/gorm"
	"gorm.io/gorm/clause"
)

var _ Field = &BoolField{}

type BoolField struct {
	baseField

	Eq *bool
}

// IsEmpty 判断传入的属性是否都为空，如果参数为空表示对所有属性进行判断为空
func (f *BoolField) IsEmpty(attrs ...interface{}) bool {
	if f == nil {
		return true
	}

	if len(attrs) == 0 {
		attrs = append(attrs, f.Eq)
	}

	for _, attr := range attrs {
		if !f.isEmpty(attr) {
			return false
		}
	}

	return true
}

func (f *BoolField) GetEq() *bool {
	if f == nil {
		return nil
	}

	return f.Eq
}

func (f *BoolField) Unmarshal(op string, value interface{}) error {
	switch op {
	case eq:
		b, err := f.valueToBool(value)
		if err != nil {
			return err
		}

		setFieldByTag(f, op, &b)
	default:
		return fmt.Errorf("op [%v] isn't supported by BoolField", op)
	}

	return nil
}

func (f *BoolField) ToAndWhere(tx *gorm.DB, cols ...string) *gorm.DB {
	return f.toSQL(tx, false, cols...)
}

func (f *BoolField) ToOrWhere(tx *gorm.DB, cols ...string) *gorm.DB {
	return f.toSQL(tx, true, cols...)
}

func (f *BoolField) toSQL(tx *gorm.DB, isOr bool, cols ...string) *gorm.DB {
	if f == nil {
		return tx
	}

	col := f.name
	if len(cols) != 0 {
		col = cols[0]
	}

	exprs := []clause.Expression{}

	if !f.isNull(f.Eq) {
		exprs = append(exprs, gorm.Expr(fmt.Sprintf("%s = ?", col), *f.Eq))
	}

	for _, expr := range exprs {
		if isOr {
			tx = tx.Or(expr)
		} else {
			tx = tx.Where(expr)
		}
	}

	return tx
}

func (f *BoolField) Merge(baseline Field) error {
	b, ok := baseline.(*BoolField)
	if !ok {
		return errWrongFieldType
	}

	return f.mergeEq(b)
}

func (f *BoolField) mergeEq(baseline *BoolField) error {
	// 如果两者eq都有值，但是不相同，就报错
	if !f.isNull(f.Eq) && !f.isNull(baseline.Eq) {
		if *f.Eq != *baseline.Eq {
			return errUnmatchedEq
		}
	}

	// 如果当前eq没有值，基准eq有值，就直接赋值给当前eq
	if f.isNull(f.Eq) && !f.isNull(baseline.Eq) {
		f.Eq = lo.ToPtr[bool](*baseline.Eq)
	}

	return nil
}

func (f *BoolField) valueToBool(value interface{}) (bool, error) {
	switch v := value.(type) {
	case bool:
		return v, nil
	case json.Number:
		i64, err := v.Int64()
		if err != nil {
			return false, errInvalidBool
		}

		return i64 != 0, nil
	default:
		return false, errInvalidBool
	}
}
