package db

import (
	"strings"

	"gorm.io/gorm"
)

func QuoteTo(tx *gorm.DB, names ...string) string {
	var builder strings.Builder

	quotedNames := make([]string, len(names))

	for i, name := range names {
		tx.Dialector.QuoteTo(&builder, name)
		quotedNames[i] = builder.String()
		builder.Reset()
	}

	return strings.Join(quotedNames, ".")
}
