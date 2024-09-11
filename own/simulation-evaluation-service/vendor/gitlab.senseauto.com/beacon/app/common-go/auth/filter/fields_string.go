package filter

import (
	"fmt"
	"strings"

	"github.com/samber/lo"
	"gitlab.senseauto.com/beacon/app/common-go/client/sqldb"
	"gorm.io/gorm"
	"gorm.io/gorm/clause"
)

var _ Field = &StringField{}

type StringField struct {
	baseField

	Eq       *string
	Neq      *string
	Prefix   *string
	Suffix   *string
	Infix    *string
	In       *[]string
	NotIn    *[]string
	PrefixIn *[]string
	SuffixIn *[]string
	InfixIn  *[]string
}

// IsEmpty 判断传入的属性是否都为空，如果参数为空表示对所有属性进行判断为空
func (f *StringField) IsEmpty(attrs ...interface{}) bool {
	if f == nil {
		return true
	}

	if len(attrs) == 0 {
		attrs = append(attrs, f.Eq, f.Neq, f.Prefix, f.Suffix, f.Infix, f.In, f.NotIn, f.PrefixIn, f.SuffixIn, f.InfixIn)
	}

	for _, attr := range attrs {
		if !f.isEmpty(attr) {
			return false
		}
	}

	return true
}

func (f *StringField) GetEq() *string {
	if f == nil {
		return nil
	}

	return f.Eq
}

func (f *StringField) GetNeq() *string {
	if f == nil {
		return nil
	}

	return f.Neq
}

func (f *StringField) GetPrefix() *string {
	if f == nil {
		return nil
	}

	return f.Prefix
}

func (f *StringField) GetSuffix() *string {
	if f == nil {
		return nil
	}

	return f.Suffix
}

func (f *StringField) GetInfix() *string {
	if f == nil {
		return nil
	}

	return f.Infix
}

func (f *StringField) GetIn() *[]string {
	if f == nil {
		return nil
	}

	return f.In
}

func (f *StringField) GetNotIn() *[]string {
	if f == nil {
		return nil
	}

	return f.NotIn
}

func (f *StringField) GetPrefixIn() *[]string {
	if f == nil {
		return nil
	}

	return f.PrefixIn
}

func (f *StringField) GetSuffixIn() *[]string {
	if f == nil {
		return nil
	}

	return f.SuffixIn
}

func (f *StringField) GetInfixIn() *[]string {
	if f == nil {
		return nil
	}

	return f.InfixIn
}

func (f *StringField) Unmarshal(op string, value interface{}) error {
	switch op {
	case eq, neq, prefix, suffix, infix:
		str, err := f.valueToString(value)
		if err != nil {
			return err
		}

		setFieldByTag(f, op, &str)
	case in, notin, prefixin, suffixin, infixin:
		strArr, err := f.valueToStringSlice(value)
		if err != nil {
			return err
		}

		setFieldByTag(f, op, &strArr)
	default:
		return fmt.Errorf("op [%v] isn't supported by StringField", op)
	}

	return nil
}

func (f *StringField) ToAndWhere(tx *gorm.DB, cols ...string) *gorm.DB {
	return f.toSQL(tx, false, cols...)
}

func (f *StringField) ToOrWhere(tx *gorm.DB, cols ...string) *gorm.DB {
	return f.toSQL(tx, true, cols...)
}

//nolint:funlen
func (f *StringField) toSQL(tx *gorm.DB, isOr bool, cols ...string) *gorm.DB {
	if f == nil {
		return tx
	}

	col := f.name
	if len(cols) != 0 {
		col = cols[0]
	}

	escape := sqldb.SQLEscape
	exprs := []clause.Expression{}

	if !f.isNull(f.Eq) {
		exprs = append(exprs, gorm.Expr(fmt.Sprintf("%s = ?", col), *f.Eq))
	}

	if !f.isNull(f.Neq) {
		exprs = append(exprs, gorm.Expr(fmt.Sprintf("%s <> ?", col), *f.Neq))
	}

	if !f.isNull(f.Prefix) {
		exprs = append(exprs, gorm.Expr(fmt.Sprintf("%s LIKE ?", col), fmt.Sprintf("%s%%", escape(*f.Prefix))))
	}

	if !f.isNull(f.Suffix) {
		exprs = append(exprs, gorm.Expr(fmt.Sprintf("%s LIKE ?", col), fmt.Sprintf("%%%s", escape(*f.Suffix))))
	}

	if !f.isNull(f.Infix) {
		exprs = append(exprs, gorm.Expr(fmt.Sprintf("%s LIKE ?", col), fmt.Sprintf("%%%s%%", escape(*f.Infix))))
	}

	if !f.isNull(f.In) {
		exprs = append(exprs, gorm.Expr(fmt.Sprintf("%s IN ?", col), *f.In))
	}

	if !f.isNull(f.NotIn) {
		exprs = append(exprs, gorm.Expr(fmt.Sprintf("%s NOT IN ?", col), *f.NotIn))
	}

	if !f.isNull(f.PrefixIn) {
		if len(*f.PrefixIn) <= 1 {
			for _, prefix := range *f.PrefixIn {
				exprs = append(exprs, gorm.Expr(fmt.Sprintf("%s LIKE ?", col), fmt.Sprintf("%s%%", escape(prefix))))
			}
		} else {
			prefixRegx := []string{}

			for _, prefix := range *f.PrefixIn {
				prefixRegx = append(prefixRegx, fmt.Sprintf("(^%s)", escape(prefix)))
			}

			if sqldb.CheckDBType(tx) == sqldb.DBTypePostgres {
				exprs = append(exprs, gorm.Expr(fmt.Sprintf("%s ~ ?", col), strings.Join(prefixRegx, "|")))
			} else {
				exprs = append(exprs, gorm.Expr(fmt.Sprintf("%s RLIKE ?", col), strings.Join(prefixRegx, "|")))
			}
		}
	}

	if !f.isNull(f.SuffixIn) {
		if len(*f.SuffixIn) <= 1 {
			for _, suffix := range *f.SuffixIn {
				exprs = append(exprs, gorm.Expr(fmt.Sprintf("%s LIKE ?", col), fmt.Sprintf("%%%s", escape(suffix))))
			}
		} else {
			suffixRegx := []string{}

			for _, suffix := range *f.SuffixIn {
				suffixRegx = append(suffixRegx, fmt.Sprintf("(%s$)", escape(suffix)))
			}

			if sqldb.CheckDBType(tx) == sqldb.DBTypePostgres {
				exprs = append(exprs, gorm.Expr(fmt.Sprintf("%s ~ ?", col), strings.Join(suffixRegx, "|")))
			} else {
				exprs = append(exprs, gorm.Expr(fmt.Sprintf("%s RLIKE ?", col), strings.Join(suffixRegx, "|")))
			}
		}
	}

	if !f.isNull(f.InfixIn) {
		if len(*f.InfixIn) <= 1 {
			for _, infix := range *f.InfixIn {
				exprs = append(exprs, gorm.Expr(fmt.Sprintf("%s LIKE ?", col), fmt.Sprintf("%%%s%%", escape(infix))))
			}
		} else {
			infixRegx := []string{}

			for _, infix := range *f.InfixIn {
				infixRegx = append(infixRegx, fmt.Sprintf("(%s)", escape(infix)))
			}

			if sqldb.CheckDBType(tx) == sqldb.DBTypePostgres {
				exprs = append(exprs, gorm.Expr(fmt.Sprintf("%s ~ ?", col), strings.Join(infixRegx, "|")))
			} else {
				exprs = append(exprs, gorm.Expr(fmt.Sprintf("%s RLIKE ?", col), strings.Join(infixRegx, "|")))
			}
		}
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

func (f *StringField) Merge(baseline Field) error {
	b, ok := baseline.(*StringField)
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

func (f *StringField) mergeEq(baseline *StringField) error {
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

func (f *StringField) mergeIn(baseline *StringField) error {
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
		f.setDefault(&f.In, &[]string{})
		*f.In = append(*f.In, *baseline.In...)
	}

	// 如果当前in字段不为空，进行去重
	if !f.isNull(f.In) {
		f.In = lo.ToPtr(lo.Uniq(*f.In))
	}

	return nil
}

func (f *StringField) mergeRange(baseline *StringField) error {
	mergeFix := func(
		dstSingle, baseSingle **string,
		dstSlice, baseSlice **[]string,
		checker func(string, string) bool,
	) error {
		// 如果基准值slice字段不为空，就直接append到当前slice字段中
		if !f.isNull(*baseSlice) {
			f.setDefault(dstSlice, &[]string{})
			**dstSlice = append(**dstSlice, **baseSlice...)
		}

		// 如果当前单值字段不为空，基准单值字段也不为空
		if !f.isNull(*dstSingle) && !f.isNull(*baseSingle) {
			smallF := checker(**dstSingle, **baseSingle)
			smallB := checker(**baseSingle, **dstSingle)

			if smallB && smallF != smallB {
				// 如果基准单值的范围比当前单值小，就把当前单值设为基准单值
				*dstSingle = lo.ToPtr[string](**baseSingle)
			} else {
				// 否则就把基准单值加到当前slice字段中
				f.setDefault(dstSlice, &[]string{})
				**dstSlice = append(**dstSlice, **baseSingle)
			}
		}

		// 如果当前单值为空，基准单值不为空，就直接赋值给当前单值
		if f.isNull(*dstSingle) && !f.isNull(*baseSingle) {
			*dstSingle = lo.ToPtr[string](**baseSingle)
		}

		// 如果当前slice字段不为空，而且当前单值字段也不为空，就附加到slice字段中
		if !f.isNull(*dstSlice) && !f.isNull(*dstSingle) {
			**dstSlice = append(**dstSlice, **dstSingle)
			*dstSingle = nil
		}

		// 如果当前slice字段不为空，进行去重
		if !f.isNull(*dstSlice) {
			*dstSlice = lo.ToPtr(lo.Uniq(**dstSlice))
		}

		return nil
	}

	if err := mergeFix(&f.Prefix, &baseline.Prefix, &f.PrefixIn, &baseline.PrefixIn, strings.HasPrefix); err != nil {
		return err
	}

	if err := mergeFix(&f.Suffix, &baseline.Suffix, &f.SuffixIn, &baseline.SuffixIn, strings.HasSuffix); err != nil {
		return err
	}

	if err := mergeFix(&f.Infix, &baseline.Infix, &f.InfixIn, &baseline.InfixIn, strings.Contains); err != nil {
		return err
	}

	return nil
}

func (f *StringField) mergeNot(baseline *StringField) error {
	// 如果基准值notin不为空，就直接append到当前notin中
	if !f.isNull(baseline.NotIn) {
		f.setDefault(&f.NotIn, &[]string{})
		*f.NotIn = append(*f.NotIn, *baseline.NotIn...)
	}

	// 如果两个neq都有值，就把基准neq加到当前notin中
	if !f.isNull(f.Neq) && !f.isNull(baseline.Neq) {
		f.setDefault(&f.NotIn, &[]string{})
		*f.NotIn = append(*f.NotIn, *baseline.Neq)
	}

	// 如果当前neq没有值，基准neq有值，就把基准neq赋值给当前neq
	if f.isNull(f.Neq) && !f.isNull(baseline.Neq) {
		f.Neq = lo.ToPtr(*baseline.Neq)
	}

	// 如果当前notin不为空，而且当前neq也不为空，就附加到notin中
	if !f.isNull(f.NotIn) && !f.isNull(f.Neq) {
		*f.NotIn = append(*f.NotIn, *f.Neq)
		f.Neq = nil
	}

	// 如果当前notin字段不为空，进行去重
	if !f.isNull(f.NotIn) {
		f.NotIn = lo.ToPtr(lo.Uniq(*f.NotIn))
	}

	return nil
}

func (f *StringField) isValid() bool {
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
		notin := []string{}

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

	return true
}

func (f *StringField) isInRange(v string) bool {
	// 如果prefix不为空，需要满足前缀条件
	if !f.isNull(f.Prefix) && !strings.HasPrefix(v, *f.Prefix) {
		return false
	}

	// 如果prefix_in不为空
	if !f.isNull(f.PrefixIn) {
		for _, prefix := range *f.PrefixIn {
			// 待检查的值需要满足前缀条件
			if !strings.HasPrefix(v, prefix) {
				return false
			}
		}
	}

	// 如果suffix不为空，需要满足后缀条件
	if !f.isNull(f.Suffix) && !strings.HasSuffix(v, *f.Suffix) {
		return false
	}

	// 如果suffix_in不为空
	if !f.isNull(f.SuffixIn) {
		for _, suffix := range *f.SuffixIn {
			// 待检查的值需要满足后缀条件
			if !strings.HasSuffix(v, suffix) {
				return false
			}
		}
	}

	// 如果infix不为空，需要满足中缀条件
	if !f.isNull(f.Infix) && !strings.Contains(v, *f.Infix) {
		return false
	}

	// 如果infix_in不为空
	if !f.isNull(f.InfixIn) {
		for _, infix := range *f.InfixIn {
			// 待检查的值需要满足中缀条件
			if !strings.Contains(v, infix) {
				return false
			}
		}
	}

	return true
}

func (f *StringField) uniform() error {
	if !f.isNull(f.Eq) {
		f.Neq = nil
		f.Prefix = nil
		f.Suffix = nil
		f.Infix = nil
		f.In = nil
		f.NotIn = nil
		f.PrefixIn = nil
		f.SuffixIn = nil
		f.InfixIn = nil
	}

	if !f.isNull(f.In) {
		in := []string{}

		for _, i := range *f.In {
			if f.isInRange(i) {
				in = append(in, i)
			}
		}

		f.In = &in
		f.Prefix = nil
		f.Suffix = nil
		f.Infix = nil
		f.PrefixIn = nil
		f.SuffixIn = nil
		f.InfixIn = nil
	}

	if !f.isNull(f.Neq) && !f.isInRange(*f.Neq) {
		f.Neq = nil
	}

	if !f.isNull(f.NotIn) {
		notin := []string{}

		for _, i := range *f.NotIn {
			if f.isInRange(i) {
				notin = append(notin, i)
			}
		}

		f.NotIn = lo.ToPtr(notin)
	}

	return nil
}

func (f *StringField) valueToString(value interface{}) (string, error) {
	v, ok := value.(string)
	if !ok {
		return "", errInvalidString
	}

	return v, nil
}

func (f *StringField) valueToStringSlice(value interface{}) ([]string, error) {
	iArr, ok := value.([]interface{})
	if !ok {
		return nil, errInvalidInterfaceSlice
	}

	strArr := []string{}

	for _, iv := range iArr {
		str, err := f.valueToString(iv)
		if err != nil {
			return nil, err
		}

		strArr = append(strArr, str)
	}

	return strArr, nil
}
