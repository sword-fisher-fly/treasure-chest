package auth

import (
	"strconv"
	"strings"
	"time"

	"github.com/open-policy-agent/opa/ast"
	"github.com/open-policy-agent/opa/rego"
	"github.com/open-policy-agent/opa/types"
	"gitlab.senseauto.com/beacon/app/common-go/lib"
)

func CreateTimeParseFunc() func(r *rego.Rego) {
	return rego.Function1(
		&rego.Function{
			Name: "time_parse",
			Decl: types.NewFunction(types.Args(types.S), types.N),
		},
		func(_ rego.BuiltinContext, a *ast.Term) (*ast.Term, error) {
			var strTime string

			if err := ast.As(a.Value, &strTime); err != nil {
				return nil, err
			}

			t, err := time.Parse("2006-01-02T15:04:05Z", strTime)
			if err != nil {
				return nil, err
			}

			return &ast.Term{Value: ast.Number(strconv.FormatInt(lib.ToMilliSeconds(t), 10))}, nil
		},
	)
}

func CreateStartsWithInFunc() func(r *rego.Rego) {
	return createStringPartCheckFunc("startswith_in", strings.HasPrefix)
}

func CreateEndsWithInFunc() func(r *rego.Rego) {
	return createStringPartCheckFunc("endswith_in", strings.HasSuffix)
}

func CreateContainsInFunc() func(r *rego.Rego) {
	return createStringPartCheckFunc("contains_in", strings.Contains)
}

func createStringPartCheckFunc(name string, checkFunc func(string, string) bool) func(r *rego.Rego) {
	return rego.Function2(
		&rego.Function{
			Name: name,
			Decl: types.NewFunction(types.Args(types.A, types.NewArray(nil, types.S)), types.B),
		},
		func(_ rego.BuiltinContext, a, b *ast.Term) (*ast.Term, error) {
			var (
				strVal  string
				strVals []string
				strOpts []string
			)

			if err := ast.As(b.Value, &strOpts); err != nil {
				return nil, err
			}

			err := ast.As(a.Value, &strVal)
			if err == nil {
				for _, v := range strOpts {
					if checkFunc(strVal, v) {
						return ast.BooleanTerm(true), nil
					}
				}

				return ast.BooleanTerm(false), nil
			}

			err = ast.As(a.Value, &strVals)
			if err == nil {
				for _, s := range strVals {
					check := false
					for _, v := range strOpts {
						if checkFunc(s, v) {
							check = true
							break
						}
					}

					if !check {
						return ast.BooleanTerm(false), nil
					}
				}

				return ast.BooleanTerm(true), nil
			}

			return nil, err
		},
	)
}

func CreateResourceEnforcer(opts ...func(*rego.Rego)) *rego.Rego {
	opts = append(opts, rego.Query("data.policy.resource_allow"))
	opts = append(opts, CreateTimeParseFunc())
	opts = append(opts, CreateStartsWithInFunc())
	opts = append(opts, CreateEndsWithInFunc())
	opts = append(opts, CreateContainsInFunc())

	return rego.New(opts...)
}
