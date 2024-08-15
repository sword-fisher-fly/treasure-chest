package filter

import (
	"encoding/json"
	"fmt"
	"strconv"

	"github.com/samber/lo"
	"golang.org/x/exp/constraints"
	"gorm.io/gorm"
	"gorm.io/gorm/clause"
)

var _ Field = &NumberField[int]{}

type UInt32Field = NumberField[uint32]
type UInt64Field = NumberField[uint64]
type Int32Field = NumberField[int32]
type Int64Field = NumberField[int64]
type Float64Field = NumberField[float64]

type Number interface {
	constraints.Integer | constraints.Float
}

type NumberField[E Number] struct {
	baseField

	Eq    *E
	Neq   *E
	Gt    *E
	Gte   *E
	Lt    *E
	Lte   *E
	In    *[]E
	NotIn *[]E
}

// IsEmpty 判断传入的属性是否都为空，如果参数为空表示对所有属性进行判断为空
func (f *NumberField[E]) IsEmpty(attrs ...any) bool {
	if f == nil {
		return true
	}

	if len(attrs) == 0 {
		attrs = append(attrs, f.Eq, f.Neq, f.Gt, f.Gte, f.Lt, f.Lte, f.In, f.NotIn)
	}

	for _, attr := range attrs {
		if !f.isEmpty(attr) {
			return false
		}
	}

	return true
}

func (f *NumberField[E]) GetEq() *E {
	if f == nil {
		return nil
	}

	return f.Eq
}

func (f *NumberField[E]) GetNeq() *E {
	if f == nil {
		return nil
	}

	return f.Neq
}

func (f *NumberField[E]) GetGt() *E {
	if f == nil {
		return nil
	}

	return f.Gt
}

func (f *NumberField[E]) GetGte() *E {
	if f == nil {
		return nil
	}

	return f.Gte
}

func (f *NumberField[E]) GetLt() *E {
	if f == nil {
		return nil
	}

	return f.Lt
}

func (f *NumberField[E]) GetLte() *E {
	if f == nil {
		return nil
	}

	return f.Lte
}

func (f *NumberField[E]) GetIn() *[]E {
	if f == nil {
		return nil
	}

	return f.In
}

func (f *NumberField[E]) GetNotIn() *[]E {
	if f == nil {
		return nil
	}

	return f.NotIn
}

func (f *NumberField[E]) Unmarshal(op string, value interface{}) error {
	switch op {
	case eq, neq, gte, gt, lte, lt:
		i64, err := f.valueToNumber(value)
		if err != nil {
			return err
		}

		setFieldByTag(f, op, &i64)
	case in, notin:
		i64Arr, err := f.valueToNumberSlice(value)
		if err != nil {
			return err
		}

		setFieldByTag(f, op, &i64Arr)
	default:
		return fmt.Errorf("op [%v] isn't supported by NumberField", op)
	}

	return nil
}

func (f *NumberField[E]) ToAndWhere(tx *gorm.DB, cols ...string) *gorm.DB {
	return f.toSQL(tx, false, cols...)
}

func (f *NumberField[E]) ToOrWhere(tx *gorm.DB, cols ...string) *gorm.DB {
	return f.toSQL(tx, true, cols...)
}

func (f *NumberField[E]) toSQL(tx *gorm.DB, isOr bool, cols ...string) *gorm.DB {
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

	if !f.isNull(f.Neq) {
		exprs = append(exprs, gorm.Expr(fmt.Sprintf("%s <> ?", col), *f.Neq))
	}

	if !f.isNull(f.Gt) {
		exprs = append(exprs, gorm.Expr(fmt.Sprintf("%s > ?", col), *f.Gt))
	}

	if !f.isNull(f.Gte) {
		exprs = append(exprs, gorm.Expr(fmt.Sprintf("%s >= ?", col), *f.Gte))
	}

	if !f.isNull(f.Lt) {
		exprs = append(exprs, gorm.Expr(fmt.Sprintf("%s < ?", col), *f.Lt))
	}

	if !f.isNull(f.Lte) {
		exprs = append(exprs, gorm.Expr(fmt.Sprintf("%s <= ?", col), *f.Lte))
	}

	if !f.isNull(f.In) {
		exprs = append(exprs, gorm.Expr(fmt.Sprintf("%s IN ?", col), *f.In))
	}

	if !f.isNull(f.NotIn) {
		exprs = append(exprs, gorm.Expr(fmt.Sprintf("%s NOT IN ?", col), *f.NotIn))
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

func (f *NumberField[E]) Merge(baseline Field) error {
	b, ok := baseline.(*NumberField[E])
	if !ok {
		return errWrongFieldType
	}

	if err := f.mergeEq(b); err != nil {
		return err
	}

	if err := f.mergeIn(b); err != nil {
		return err
	}

	if err := f.mergeRange(b); err != nil {
		return err
	}

	if err := f.mergeNot(b); err != nil {
		return err
	}

	if ok := f.isValid(); !ok {
		return errInvalidField
	}

	if err := f.uniform(); err != nil {
		return err
	}

	return nil
}

func (f *NumberField[E]) mergeEq(baseline *NumberField[E]) error {
	// 如果两者eq都有值，但是不相同，就报错
	if !f.isNull(f.Eq) && !f.isNull(baseline.Eq) {
		if *f.Eq != *baseline.Eq {
			return errUnmatchedEq
		}
	}

	// 如果当前eq没有值，基准eq有值，就直接赋值给当前eq
	if f.isNull(f.Eq) && !f.isNull(baseline.Eq) {
		f.Eq = lo.ToPtr(*baseline.Eq)
	}

	return nil
}

func (f *NumberField[E]) mergeIn(baseline *NumberField[E]) error {
	// 如果两个对象都有in的值，则取两者的交集
	if !f.isNull(f.In) && !f.isNull(baseline.In) {
		res := lo.Intersect(*f.In, *baseline.In)
		if len(res) == 0 {
			return errNoIntersection
		}

		f.In = lo.ToPtr(res)
	}

	// 如果当前in没有值，而基准in有值，就直接赋值给当前in
	if f.isNull(f.In) && !f.isNull(baseline.In) {
		f.setDefault(&f.In, &[]E{})
		*f.In = append(*f.In, *baseline.In...)
	}

	return nil
}

func (f *NumberField[E]) mergeRange(baseline *NumberField[E]) error {
	// 合并两个对象的范围值
	if !f.isNull(baseline.Gt) && (f.isNull(f.Gt) || *f.Gt < *baseline.Gt) {
		f.Gt = lo.ToPtr(*baseline.Gt)
	}

	if !f.isNull(baseline.Lt) && (f.isNull(f.Lt) || *f.Lt > *baseline.Lt) {
		f.Lt = lo.ToPtr(*baseline.Lt)
	}

	if !f.isNull(baseline.Gte) && (f.isNull(f.Gte) || *f.Gte < *baseline.Gte) {
		f.Gte = lo.ToPtr(*baseline.Gte)
	}

	if !f.isNull(baseline.Lte) && (f.isNull(f.Lte) || *f.Lte > *baseline.Lte) {
		f.Lte = lo.ToPtr(*baseline.Lte)
	}

	return nil
}

func (f *NumberField[E]) mergeNot(baseline *NumberField[E]) error {
	// 如果基准值notin不为空，就直接append到当前notin中
	if !f.isNull(baseline.NotIn) {
		f.setDefault(&f.NotIn, &[]E{})
		*f.NotIn = append(*f.NotIn, *baseline.NotIn...)
	}

	// 如果两个neq都有值，就把基准neq加到当前notin中
	if !f.isNull(f.Neq) && !f.isNull(baseline.Neq) {
		f.setDefault(&f.NotIn, &[]E{})
		*f.NotIn = append(*f.NotIn, *baseline.Neq)
	}

	// 如果当前neq没有值，基准neq有值，就把基准neq赋值给当前neq
	if f.isNull(f.Neq) && !f.isNull(baseline.Neq) {
		f.Neq = lo.ToPtr(*baseline.Neq)
	}

	return nil
}

func (f *NumberField[E]) isValid() bool {
	// 如果eq不为空
	if !f.isNull(f.Eq) {
		// 如果in不为空，eq的值必须在其中，不然不合理
		if !f.isNull(f.In) && !lo.Contains(*f.In, *f.Eq) {
			return false
		}

		// 如果neq不为空，两者不能相同，不然不合理
		if !f.isNull(f.Neq) && *f.Eq == *f.Neq {
			return false
		}

		// 如果notin不为空，eq的值不能在其中，不然不合理
		if !f.isNull(f.NotIn) && lo.Contains(*f.NotIn, *f.Eq) {
			return false
		}

		// 检查eq是否在范围内
		if ok := f.isInRange(*f.Eq); !ok {
			return false
		}
	}

	// 如果eq为空，in不为空
	if !f.isNull(f.In) {
		notin := []E{}

		if !f.isNull(f.Neq) {
			notin = append(notin, *f.Neq)
		}

		if !f.isNull(f.NotIn) {
			notin = append(notin, *f.NotIn...)
		}

		// 如果notin的值和in的值完全重合，则不合理
		ins := lo.Intersect(*f.In, notin)
		if len(ins) == len(*f.In) {
			return false
		}

		for _, i := range *f.In {
			// 检查in的值是否在范围内
			if ok := f.isInRange(i); !ok {
				return false
			}
		}
	}

	// 判断上限下限的合理性
	if ok := f.isValidRange(); !ok {
		return false
	}

	return true
}

func (f *NumberField[E]) isValidRange() bool {
	if !f.isNull(f.Gt) && !f.isNull(f.Lt) && *f.Gt >= *f.Lt {
		return false
	}

	if !f.isNull(f.Gte) && !f.isNull(f.Lte) && *f.Gte > *f.Lte {
		return false
	}

	if !f.isNull(f.Gt) && !f.isNull(f.Lte) && *f.Gt >= *f.Lte {
		return false
	}

	if !f.isNull(f.Gte) && !f.isNull(f.Lt) && *f.Gte >= *f.Lt {
		return false
	}

	return true
}

func (f *NumberField[E]) isInRange(v E) bool {
	// 如果gt不为空，不能小于等于gt值
	if !f.isNull(f.Gt) && v <= *f.Gt {
		return false
	}

	// 如果gte不为空，不能小于gte值
	if !f.isNull(f.Gte) && v < *f.Gte {
		return false
	}

	// 如果lt不为空，不能大于等于lt值
	if !f.isNull(f.Lt) && v >= *f.Lt {
		return false
	}

	// 如果lte不为空，不能大于lte值
	if !f.isNull(f.Lte) && v < *f.Lte {
		return false
	}

	return true
}

func (f *NumberField[E]) uniform() error {
	if !f.isNull(f.Eq) {
		f.Neq = nil
		f.Gt = nil
		f.Gte = nil
		f.Lt = nil
		f.Lte = nil
		f.In = nil
		f.NotIn = nil
	}

	if !f.isNull(f.NotIn) && !f.isNull(f.Neq) {
		*f.NotIn = append(*f.NotIn, *f.Neq)
		f.Neq = nil
	}

	// 合并当前范围值，取更小的范围
	if !f.isNull(f.Gt) && !f.isNull(f.Gte) {
		if *f.Gt >= *f.Gte {
			f.Gte = nil
		} else {
			f.Gt = nil
		}
	}

	if !f.isNull(f.Lt) && !f.isNull(f.Lte) {
		if *f.Lt <= *f.Lte {
			f.Lte = nil
		} else {
			f.Lt = nil
		}
	}

	if !f.isNull(f.In) {
		in := []E{}

		for _, i := range *f.In {
			if f.isInRange(i) {
				in = append(in, i)
			}
		}

		f.In = lo.ToPtr(in)
		f.Gt = nil
		f.Gte = nil
		f.Lt = nil
		f.Lte = nil
	}

	if !f.isNull(f.Neq) && !f.isInRange(*f.Neq) {
		f.Neq = nil
	}

	if !f.isNull(f.NotIn) {
		notin := []E{}

		for _, i := range *f.NotIn {
			if f.isInRange(i) {
				notin = append(notin, i)
			}
		}

		f.NotIn = lo.ToPtr(notin)
	}

	return nil
}

func (f *NumberField[E]) valueToNumber(value interface{}) (E, error) {
	switch v := value.(type) {
	case E:
		return v, nil
	case json.Number:
		i64, err := strconv.ParseInt(v.String(), 10, 64)
		if err != nil {
			return 0, errInvalidNumber
		}

		return E(i64), nil
	default:
		return 0, errInvalidNumber
	}
}

func (f *NumberField[E]) valueToNumberSlice(value interface{}) ([]E, error) {
	iArr, ok := value.([]interface{})
	if !ok {
		return nil, errInvalidInterfaceSlice
	}

	nArr := []E{}

	for _, iv := range iArr {
		n, err := f.valueToNumber(iv)
		if err != nil {
			return nil, err
		}

		nArr = append(nArr, n)
	}

	return nArr, nil
}
