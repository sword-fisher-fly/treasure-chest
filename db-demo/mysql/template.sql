CREATE TABLE IF NOT EXISTS `device_info` (
    `id` bigint NOT NULL COMMENT '设备编号',
    `tenant_id` bigint NOT NULL COMMENT '租户编号',
    `symphony_id` varchar(100) DEFAULT NULL COMMENT 'symphony 设备编号',
    `device_type` bigint NOT NULL COMMENT '设备类型',
    `device_sn` varchar(150) DEFAULT NULL,
    `extra_sn` varchar(100) NOT NULL COMMENT '设备其他编号，对于车辆而言，使用车牌信息',
    `name` varchar(150) DEFAULT NULL,
    `company` varchar(50) NOT NULL COMMENT '公司名称',
    `manufacturer` varchar(50) NOT NULL COMMENT '设备制造商',
    `model` varchar(50) NOT NULL COMMENT '设备型号',
    `attr` json,
    `description` varchar(200) NOT NULL COMMENT '设备描述信息',
    `status` int NOT NULL COMMENT '状态：-1 表示被删除、不可用，0 表示编辑中（可以修改序列号等），1 表示使用中，2 表示暂停使用（禁用）',
    `created_at` bigint NOT NULL COMMENT '创建时间',
    `created_by` bigint NOT NULL COMMENT '创建人员',
    `updated_at` bigint NOT NULL COMMENT '修改时间',
    `updated_by` bigint NOT NULL COMMENT '修改人员',
    `expired_at` bigint NOT NULL COMMENT '过期时间',
    PRIMARY KEY (`id`),
    KEY `symphony_id_index` (`symphony_id`),
    KEY `device_sn_index` (`device_sn`),
    KEY `device_company_index` (`company`),
    KEY `device_status_index` (`status`),
    KEY `device_created_by_index` (`created_by`),
    KEY `device_updated_by_index` (`updated_by`),
    KEY `device_info_tenant_id_index` (`tenant_id`),
    KEY `device_device_type_index` (`device_type`),
    KEY `device_name_index` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='设备信息';

ALTER TABLE device_state ADD COLUMN fault_status bigint DEFAULT 0 COMMENT '车辆异常状态' AFTER `running_state`;

ALTER TABLE `electric_fence` DROP COLUMN `vehicle_ids`;

