package auth

import (
	"context"
	"encoding/json"
	"fmt"
	"reflect"
	"strings"

	"github.com/iancoleman/strcase"
	"github.com/open-policy-agent/opa/ast"
	"github.com/open-policy-agent/opa/rego"
	"github.com/open-policy-agent/opa/storage"
	"github.com/open-policy-agent/opa/storage/inmem"
	rego_util "github.com/open-policy-agent/opa/util"
	cmflt "gitlab.senseauto.com/beacon/app/common-go/auth/filter"
	cmerror "gitlab.senseauto.com/beacon/app/common-go/error"
)

type EnforceResult struct {
	isDirectAllowed bool
	result          Output
	unknowns        []string
}

func (r *EnforceResult) IsAllowed() bool {
	return r.isDirectAllowed
}

func (r *EnforceResult) Fill(filter interface{}) error {
	ptrFilterValue := reflect.ValueOf(filter)
	if ptrFilterValue.Kind() != reflect.Ptr || ptrFilterValue.IsNil() {
		return cmerror.InternalServerError.WithMessage("filter must be a pointer and can't be nil")
	}

	filterValue := reflect.Indirect(ptrFilterValue)
	filterType := filterValue.Type()

	if filterType.Kind() != reflect.Struct {
		return cmerror.InternalServerError.WithMessage("filter must be a struct")
	}

	ptrBaseFilterValue := reflect.New(filterType)
	baseFilterValue := reflect.Indirect(ptrBaseFilterValue)

	filterMapper := r.createFieldMapper(filterType, filterValue)
	baseFilterMapper := r.createFieldMapper(filterType, baseFilterValue)

	pq := r.result.Partial
	for _, queries := range pq.Queries {
		for _, expr := range queries {
			if !expr.IsCall() {
				continue
			}

			if len(expr.Operands()) != 2 {
				return cmerror.InternalServerError.WithMessage("invalid expression: just support two arguments")
			}

			operands := struct {
				Value interface{}
				Field string
			}{}

			for _, term := range expr.Operands() {
				if ast.IsConstant(term.Value) {
					v, err := ast.JSON(term.Value)
					if err != nil {
						return cmerror.InternalServerError.WithError(err)
					}

					operands.Value = v
				} else {
					operands.Field = r.trimUnknowns(term.Value.String())
				}
			}

			// 目前negated只支持in语句的情况，如下
			// not xxx in xxx
			// 其他任何情况都请使用直接的表述，比如
			// "not ==" -> "!="
			// "not >"  -> "<="
			op := r.formatOperator(expr.Operator().String(), expr.Negated)

			baseFieldValue, ok := baseFilterMapper[operands.Field]
			if !ok {
				return cmerror.Unauthorized.WithMessage(fmt.Sprintf("filter type: %T, invalid expression: missing field [%v]", filter, operands.Field))
			}

			field := baseFieldValue.Interface().(cmflt.Field)
			if err := field.Unmarshal(op, operands.Value); err != nil {
				return cmerror.InternalServerError.WithMessage(fmt.Sprintf("filter type: %T, unmarshal field [%v] failed: %v", filter, operands.Field, err))
			}
		}
	}

	for n := range filterMapper {
		baseFieldValue := baseFilterMapper[n]
		fieldValue := filterMapper[n]

		baseField := baseFieldValue.Interface().(cmflt.Field)
		field := fieldValue.Interface().(cmflt.Field)

		if err := field.Merge(baseField); err != nil {
			return cmerror.Unauthorized.WithMessage(fmt.Sprintf("filter type: %T, merge field [%v] failed: %v", filter, n, err))
		}
	}

	return nil
}

func (r *EnforceResult) Eval(ctx context.Context, data map[string]interface{}) error {
	isAllowed := false

	store, err := r.createDataStore(data)
	if err != nil {
		return cmerror.InternalServerError.WithError(err)
	}

	pq := r.result.Partial
	for _, queries := range pq.Queries {
		opts := []func(*rego.Rego){
			rego.Module("policy.rego", r.createModule(queries.String())),
			rego.Store(store),
		}
		rg := CreateResourceEnforcer(opts...)

		rs, err := rg.Eval(ctx)
		if err != nil {
			return cmerror.InternalServerError.WithError(err)
		}

		if rs.Allowed() {
			isAllowed = true
			break
		}
	}

	if !isAllowed {
		return cmerror.Unauthorized
	}

	return nil
}

func (r *EnforceResult) createModule(queries string) string {
	var sb strings.Builder

	sb.WriteString("package policy\n")
	sb.WriteString("import future.keywords.in\n")
	sb.WriteString("resource_allow {")
	sb.WriteString(queries)
	sb.WriteString("}\n")

	return sb.String()
}

func (r *EnforceResult) createDataStore(data map[string]interface{}) (storage.Store, error) {
	dataObj := map[string]interface{}{}

	for unknown, d := range data {
		us := strings.Split(unknown, ".")
		key := us[len(us)-1]

		dBytes, err := json.Marshal(d)
		if err != nil {
			return nil, err
		}

		var dObj interface{}

		if err := rego_util.UnmarshalJSON(dBytes, &dObj); err != nil {
			return nil, err
		}

		dataObj[key] = dObj
	}

	return inmem.NewFromObject(dataObj), nil
}

func (r *EnforceResult) createFieldMapper(srcType reflect.Type, srcValue reflect.Value) map[string]reflect.Value {
	fieldMapper := map[string]reflect.Value{}

	for i := 0; i < srcType.NumField(); i++ {
		fieldInfo := srcType.Field(i)

		iField := reflect.TypeOf((*cmflt.Field)(nil)).Elem()
		if !fieldInfo.Type.Implements(iField) {
			continue
		}

		jsonTag := fieldInfo.Tag.Get("json")
		jsonName := strings.Split(jsonTag, ",")[0]

		if jsonName == "" {
			jsonName = strcase.ToSnake(fieldInfo.Name)
		}

		fieldValue := srcValue.Field(i)

		if fieldValue.IsNil() {
			fieldValue.Set(reflect.New(fieldValue.Type().Elem()))
		}

		field := fieldValue.Interface().(cmflt.Field)
		field.SetName(jsonName)

		fieldMapper[jsonName] = fieldValue
	}

	return fieldMapper
}

func (r *EnforceResult) trimUnknowns(field string) string {
	for _, u := range r.unknowns {
		v := strings.TrimPrefix(field, u)
		if !strings.EqualFold(field, v) {
			return strings.TrimPrefix(v, ".")
		}
	}

	return field
}

func (r *EnforceResult) formatOperator(op string, negated bool) string {
	uniform := strings.ToLower(op)
	switch uniform {
	case "internal.member_2":
		if negated {
			return "not_in"
		}

		return "in"
	case "startswith":
		return "prefix"
	case "endswith":
		return "suffix"
	case "contains":
		return "infix"
	case "startswith_in":
		return "prefix_in"
	case "endswith_in":
		return "suffix_in"
	case "contains_in":
		return "infix_in"
	default:
		return uniform
	}
}
