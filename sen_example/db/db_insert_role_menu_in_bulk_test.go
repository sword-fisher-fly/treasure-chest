package db

import (
	"example/db/util"
	"testing"
	"time"

	"gorm.io/gorm"
	"gorm.io/gorm/clause"
)

const (
	tableNameRoleMenu = "role_menu"
)

type RoleMenu struct {
	ID        uint64 `gorm:"primaryKey"`
	RoleID    uint64
	MenuID    uint64
	CreatedAt int64 `gorm:"autoCreateTime:milli"`
	CreatedBy uint64
	UpdatedAt int64 `gorm:"autoUpdateTime:milli"`
	UpdatedBy uint64
}

func bulkUpsertRoleMenus(db *gorm.DB, tableName string, roleMenus []*RoleMenu) error {
	tx := db.Table(tableName)

	return tx.Clauses(clause.OnConflict{UpdateAll: true}).Create(roleMenus).Error
}

func TestInsertRoleMenuInBulk(t *testing.T) {
	// ms
	now := time.Now().UnixMilli()
	testcases := []struct {
		roleID   uint64
		menuIDs  []uint64
		createAt int64
		updateAt int64
	}{
		{1000, []uint64{1000001, 1000002, 1000003}, now, now},
		{2000, []uint64{2000001, 2000002, 2000003}, now, now},
	}

	//"sslmode", "disable", "TimeZone", "Asia/Shanghai"
	db := OpenDB(buildOptions("local-mysql-test", "mysql", WithUseDB())...)

	for _, tc := range testcases {
		var roleMenus []*RoleMenu
		for _, menuId := range tc.menuIDs {
			id, err := util.NextID()
			if err != nil {
				t.Fatalf("failed to generate snake id")
			}

			t.Logf("snake id: %d", id)

			roleMenus = append(roleMenus, &RoleMenu{
				ID:        id,
				RoleID:    tc.roleID,
				MenuID:    menuId,
				CreatedAt: tc.createAt,
				UpdatedAt: tc.updateAt,
			})
		}

		t.Logf("role menus: %#v", roleMenus)
		if err := bulkUpsertRoleMenus(db, tableNameRoleMenu, roleMenus); err != nil {
			t.Fatalf("failed to bulk insert role menus, err: %v", err)
		}

		time.Sleep(2 * time.Second)
	}
}
