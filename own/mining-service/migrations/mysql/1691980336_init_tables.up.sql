CREATE TABLE IF NOT EXISTS `device_task` (
    `id` bigint NOT NULL COMMENT '挖掘设备/任务映射ID',
    `device_id` bigint NOT NULL COMMENT '挖掘设备ID',
    `task_id` bigint NOT NULL COMMENT '挖掘任务ID',
    `device_slot` bigint NOT NULL COMMENT '挖掘任务槽',
    `status` int NOT NULL DEFAULT '0' COMMENT '状态 1:开启 2:停用',
    `created_at` bigint NOT NULL COMMENT '创建时间',
    `updated_at` bigint COMMENT '修改时间',
    PRIMARY KEY (`id`),
    KEY `device_task_device_id_index` (`device_id`),
    KEY `device_task_task_id_index` (`task_id`),
    KEY `device_task_device_slot_index` (`device_slot`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='挖掘设备/任务映射表';

CREATE TABLE IF NOT EXISTS `task_info` (
    `id` bigint NOT NULL COMMENT '执行任务ID',
    `device_id` bigint NOT NULL COMMENT '挖掘设备ID',
    `task_id` bigint NOT NULL COMMENT '挖掘管理服务任务ID',
    `start_time` bigint NOT NULL COMMENT '挖掘数据开始时间',
    `end_time` bigint NOT NULL COMMENT '挖掘数据结束时间',
    `status` int NOT NULL DEFAULT '-1' COMMENT '挖掘状态 0:下载中 1:已下载 2:已通知 3:已挖掘 4:已上传 5:正常完成 6:失败',
    `progress` double NOT NULL COMMENT '挖掘进度',
    `path` varchar(200) NOT NULL COMMENT 'oss存储路径',
    `fault_reason` varchar(500) COMMENT '挖掘失败原因',
    `created_at` bigint NOT NULL COMMENT '创建时间',
    `updated_at` bigint NOT NULL COMMENT '修改时间',
    PRIMARY KEY (`id`),
    KEY `task_info_device_id_index` (`device_id`),
    KEY `task_info_task_id_index` (`task_id`),
    KEY `task_info_start_time_index` (`start_time`),
    KEY `task_info_end_time_index` (`end_time`),
    KEY `task_info_status_index` (`status`),
    KEY `task_info_path_index` (`path`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='挖掘任务信息表';