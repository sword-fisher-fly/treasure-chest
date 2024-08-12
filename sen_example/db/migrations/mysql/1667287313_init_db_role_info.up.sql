-- db_test.role_menu definition

CREATE TABLE IF NOT EXISTS `role_menu` (
  `id` bigint(20) NOT NULL COMMENT '关联编号',
  `role_id` bigint(20) NOT NULL COMMENT '角色编号',
  `menu_id` bigint(20) NOT NULL COMMENT '菜单编号',
  `created_at` bigint(20) NOT NULL COMMENT '创建时间',
  `created_by` bigint(20) NOT NULL COMMENT '创建人员',
  `updated_at` bigint(20) NOT NULL COMMENT '修改时间',
  `updated_by` bigint(20) NOT NULL COMMENT '修改人员',
  PRIMARY KEY (`id`),
  KEY `role_menu_role_id_index` (`role_id`),
  KEY `role_menu_menu_id_index` (`menu_id`),
  KEY `role_menu_created_by_index` (`created_by`),
  KEY `role_menu_updated_by_index` (`updated_by`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色菜单关联表';