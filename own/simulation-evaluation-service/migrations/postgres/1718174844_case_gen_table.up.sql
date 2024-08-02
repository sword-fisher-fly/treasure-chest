--
-- Table structure for table `road_sim_case_gen_job` 
--
CREATE TABLE IF NOT EXISTS road_sim_case_gen_job (
    task_id bigint NOT NULL,
    case_gen_job_id bigint NOT NULL,
    status integer NOT NULL DEFAULT '0',
    fail_reason varchar(200) NOT NULL DEFAULT '',
    log_path VARCHAR(200) NOT NULL,
    created_at bigint NOT NULL,
    updated_at bigint NOT NULL,
    PRIMARY KEY (task_id)
);
--
-- Table `road_sim_case_gen_job` indexs 
--
CREATE INDEX IF NOT EXISTS road_sim_case_gen_job_case_gen_job_id_index ON `road_sim_case_gen_job` (case_gen_job_id);
CREATE INDEX IF NOT EXISTS road_sim_case_gen_job_status_index ON `road_sim_case_gen_job` (status);
--
-- Table `road_sim_case_gen_job` comments 
--
COMMENT ON COLUMN `road_sim_case_gen_job`.task_id IS '仿真评测任务ID';
COMMENT ON COLUMN `road_sim_case_gen_job`.case_gen_job_id IS '道路场景生成case的JobID';
COMMENT ON COLUMN `road_sim_case_gen_job`.status IS '状态: 0: 未开始 1: 进行中 2: 成功 3: 失败 4: 终止';
COMMENT ON COLUMN `road_sim_case_gen_job`.fail_reason IS 'case生成Job失败原因';
COMMENT ON COLUMN `road_sim_case_gen_job`.log_path IS 'case生成Job的OSS日志存储路径';
COMMENT ON COLUMN `road_sim_case_gen_job`.created_at IS '创建时间';
COMMENT ON COLUMN `road_sim_case_gen_job`.updated_at IS '修改时间';
COMMENT ON TABLE `road_sim_case_gen_job` IS '仿真评测道路任务与生成case的Job关联表';