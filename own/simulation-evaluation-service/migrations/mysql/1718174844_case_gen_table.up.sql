CREATE TABLE IF NOT EXISTS `road_sim_case_gen_job` (
    `id` bigint NOT NULL COMMENT '唯一标识ID',
    `task_id` bigint NOT NULL COMMENT '仿真评测任务ID',
    `case_gen_job_id` bigint NOT NULL COMMENT '道路场景生成case的JobID',
    `status` int NOT NULL DEFAULT '0' COMMENT '状态: 0. 未开始 1. 进行中 2. 成功 3. 失败 4. 终止',
    `fail_reason` varchar(200) NOT NULL DEFAULT '' COMMENT 'case生成Job失败原因',
    `log_path` VARCHAR(200) NOT NULL COMMENT 'case生成Job的OSS日志存储路径',
    `created_at` bigint NOT NULL COMMENT '创建时间',
    `updated_at` bigint NOT NULL COMMENT '修改时间',
    PRIMARY KEY (`id`),
    KEY `id_index` (`id`),
    KEY `task_id_index` (`task_id`),
    KEY `case_gen_job_id_index` (`case_gen_job_id`),
    KEY `status_index` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='仿真评测道路任务与生成case的Job关联表';