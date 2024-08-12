package db

import "testing"

//https://blog.csdn.net/doyzfly/article/details/121096806
func TestMigrateUp(t *testing.T) {
	// 命名规则
	// <num>_<usage detail>.up.sql
	if err := MigrateUp(defaultMysqlSourcePath, buildOptions("local-mysql-test", "mysql")...); err != nil {
		t.Fatalf("failed to migrate %s, err: %v", defaultMysqlSourcePath, err)
	}
}
