--
-- Table structure for table simulation_task 
--
CREATE TABLE IF NOT EXISTS simulation_task (
    id bigint NOT NULL,
    name varchar(50) NOT NULL,
    task_type integer NOT NULL DEFAULT '2',
    task_style interger NOT NULL DEFAULT '0',
    model_id bigint NOT NULL,
    start_time bigint NOT NULL,
    end_time bigint,
    env_arguments json DEFAULT NULL,
    register_host varchar(200) NOT NULL,
    task_status integer NOT NULL DEFAULT '0',
    case_group_ids json NOT NULL,
    total_case_count integer NOT NULL DEFAULT '0',
    predict_mileage double NOT NULL,
    predict_time_cost double NOT NULL,
    area_name varchar(100),
    area varchar(500),
    case_start_time bigint,
    case_end_time bigint,
    log_path varchar(200),
    count integer NOT NULL,
    desc varchar(200) NOT NULL,
    is_analysized integer NOT NULL DEFAULT '0',
    tenant_id bigint NOT NULL,
    created_at bigint NOT NULL,
    created_by bigint NOT NULL,
    updated_at bigint NOT NULL,
    updated_by bigint NOT NULL,
    PRIMARY KEY (id)
);
--
-- Table simulation_task indexs 
--
CREATE INDEX IF NOT EXISTS simulation_task_name_index ON simulation_task (name);
CREATE INDEX IF NOT EXISTS simulation_task_status_index ON simulation_task (task_status);
CREATE INDEX IF NOT EXISTS simulation_task_type_index ON simulation_task (task_type);
CREATE INDEX IF NOT EXISTS simulation_tenant_id_index ON simulation_task (tenant_id);
CREATE INDEX IF NOT EXISTS simulation_task_created_at_index ON simulation_task (created_at);
CREATE INDEX IF NOT EXISTS simulation_task_updated_at_index ON simulation_task (updated_at);
--
-- Table simulation_task comments 
--
COMMENT ON COLUMN simulation_task.id IS '任务标识';
COMMENT ON COLUMN simulation_task.name IS '任务名称';
COMMENT ON COLUMN simulation_task.task_type IS '任务类型: 1. 道路测试, 2. 场景测试';
COMMENT ON COLUMN simulation_task.task_style IS '仿真风格: 0. 关闭, 1. 平衡 2. 保守 3. 激进';
COMMENT ON COLUMN simulation_task.model_id IS '车企模型ID';
COMMENT ON COLUMN simulation_task.start_time IS '任务开始时间';
COMMENT ON COLUMN simulation_task.end_time IS '任务结束时间';
COMMENT ON COLUMN simulation_task.env_arguments IS '环境参数';
COMMENT ON COLUMN simulation_task.register_host IS '车企注册服务器';
COMMENT ON COLUMN simulation_task.task_status IS '状态: 0. ALL 1. 初始化 2. 执行中 3. 已完成 4. 暂停中';
COMMENT ON COLUMN simulation_task.case_group_ids IS '场景库IDs列表';
COMMENT ON COLUMN simulation_task.total_case_count IS '场景总数量(即时值)';
COMMENT ON COLUMN simulation_task.predict_mileage IS '任务仿真评估总里程';
COMMENT ON COLUMN simulation_task.predict_time_cost IS '任务仿真评估总耗时';
COMMENT ON COLUMN simulation_task.area_name IS '道路测试的仿真区域名称';
COMMENT ON COLUMN simulation_task.area IS '道路测试的仿真区域';
COMMENT ON COLUMN simulation_task.case_start_time IS '道路测试的case开始时间';
COMMENT ON COLUMN simulation_task.case_end_time IS '道路测试的case结束时间';
COMMENT ON COLUMN simulation_task.log_path IS '道路测试的case日志路径';
COMMENT ON COLUMN simulation_task.count IS '任务执行次数标记';
COMMENT ON COLUMN simulation_task.desc IS '任务描述';
COMMENT ON COLUMN simulation_task.is_analysized IS '是否被评估分析, 0: 未分析 1: 已分析';
COMMENT ON COLUMN simulation_task.tenant_id IS '租户(车企信息)';
COMMENT ON COLUMN simulation_task.created_at IS '创建时间';
COMMENT ON COLUMN simulation_task.created_by IS '创建人员';
COMMENT ON COLUMN simulation_task.updated_at IS '修改时间';
COMMENT ON COLUMN simulation_task.updated_by IS '修改人员';
COMMENT ON TABLE simulation_task IS '仿真任务表';

--
-- Table structure for table simulation_case_result 
--
CREATE TABLE IF NOT EXISTS simulation_case_result (
    id bigint NOT NULL,
    model_id bigint NOT NULL,
    task_id bigint NOT NULL,
    case_seq_no int NOT NULL,
    is_transitive_case int NOT NULL,
    case_id bigint NOT NULL,
    case_name varchar(200) NOT NULL,
    case_tags varchar(1000),
    case_path varchar(200),
    device_id bigint NOT NULL,
    cross_name varchar(200) NOT NULL,
    pre_case_distance double NOT NULL,
    pre_case_time double NOT NULL,
    case_distance double precision NOT NULL,
    case_time double precision NOT NULL,
    case_fail_type varchar(50),
    hmi_path varchar(200),
    log_path varchar(200),
    result varchar(200) NOT NULL,
    report varchar(500) NOT NULL,
    status integer NOT NULL,
    job_status integer NOT NULL,
    started_time bigint NOT NULL,
    finished_time bigint NOT NULL,
    tenant_id bigint NOT NULL,
    count bigint NOT NULL,
    created_at bigint NOT NULL,
    created_by bigint NOT NULL,
    updated_at bigint NOT NULL,
    updated_by bigint NOT NULL,
    PRIMARY KEY (id)
);
--
-- Table simulation_case_result indexs 
--
CREATE INDEX IF NOT EXISTS simulation_case_result_case_id_index ON simulation_case_result (case_id);
CREATE INDEX IF NOT EXISTS simulation_case_result_device_id_index ON simulation_case_result (device_id);
CREATE INDEX IF NOT EXISTS simulation_case_result_task_id_index ON simulation_case_result (task_id);
CREATE INDEX IF NOT EXISTS simulation_case_result_case_path_index ON simulation_case_result (case_path);
CREATE INDEX IF NOT EXISTS simulation_case_result_hmi_path_index ON simulation_case_result (hmi_path);
CREATE INDEX IF NOT EXISTS simulation_case_result_log_path_index ON simulation_case_result (log_path);
CREATE INDEX IF NOT EXISTS simulation_case_result_status_index ON simulation_case_result (status);
CREATE INDEX IF NOT EXISTS simulation_case_result_tenant_id_index ON simulation_case_result (tenant_id);
CREATE INDEX IF NOT EXISTS simulation_case_result_created_at_index ON simulation_case_result (created_at);
CREATE INDEX IF NOT EXISTS simulation_case_result_updated_at_index ON simulation_case_result (updated_at);
--
-- Table simulation_case_result comments 
--
COMMENT ON COLUMN simulation_case_result.id IS 'case仿真结果ID';
COMMENT ON COLUMN simulation_case_result.model_id IS '车企模型ID';
COMMENT ON COLUMN simulation_case_result.case_seq_no IS '道路测试case的顺序编号';
COMMENT ON COLUMN simulation_case_result.is_transitive_case IS '道路测试case是否为过度case';
COMMENT ON COLUMN simulation_case_result.case_id IS '仿真caseID信息';
COMMENT ON COLUMN simulation_case_result.case_name IS '仿真case名称';
COMMENT ON COLUMN simulation_case_result.case_tags IS '仿真case标签';
COMMENT ON COLUMN simulation_case_result.case_path IS '仿真case存储路径';
COMMENT ON COLUMN simulation_case_result.device_id IS 'Mec设备ID';
COMMENT ON COLUMN simulation_case_result.task_id IS '仿真任务ID';
COMMENT ON COLUMN simulation_case_result.count IS '仿真任务执行次数';
COMMENT ON COLUMN simulation_case_result.pre_case_distance IS '挖掘case评估里程';
COMMENT ON COLUMN simulation_case_result.pre_case_time IS '挖掘case评估时长';
COMMENT ON COLUMN simulation_case_result.case_distance IS '仿真case里程';
COMMENT ON COLUMN simulation_case_result.case_time IS '仿真case时长';
COMMENT ON COLUMN simulation_case_result.case_fail_type IS '仿真case失败类型';
COMMENT ON COLUMN simulation_case_result.hmi_path IS 'HMI文件路径';
COMMENT ON COLUMN simulation_case_result.log_path IS 'log文件路径';
COMMENT ON COLUMN simulation_case_result.result IS '仿真case结果详情';
COMMENT ON COLUMN simulation_case_result.report IS '仿真case报告结果';
COMMENT ON COLUMN simulation_case_result.status IS '仿真case结果状态 0. 未开始 1. 开始 2. 成功/已通过 3. 失败/未通过 4. 已终止/未通过';
COMMENT ON COLUMN simulation_case_result.job_status IS '仿真Job的实时状态 0. 未开始 1. 开始 2. 成功 3. 失败 4. 终止(待定)';
COMMENT ON COLUMN simulation_case_result.started_time IS '仿真Job开始时间';
COMMENT ON COLUMN simulation_case_result.finished_time IS '仿真Job结束时间';
COMMENT ON COLUMN simulation_case_result.tenant_id IS '租户(车企信息)';
COMMENT ON COLUMN simulation_case_result.created_at IS '创建时间';
COMMENT ON COLUMN simulation_case_result.created_by IS '创建人员';
COMMENT ON COLUMN simulation_case_result.updated_at IS '修改时间';
COMMENT ON COLUMN simulation_case_result.updated_by IS '修改人员';
COMMENT ON TABLE simulation_case_result IS '仿真case结果表';

--
-- Table structure for table simulation_job 
--
CREATE TABLE IF NOT EXISTS simulation_job (
    id bigint NOT NULL,
    task_id bigint NOT NULL,
    case_id bigint NOT NULL,
    job_name varchar(100) NOT NULL,
    service_name varchar(100) NOT NULL,
    middleware_name varchar(100) NOT NULL,
    ingressroute_name varchar(100) NOT NULL,
    status integer NOT NULL DEFAULT '1',
    desc varchar(200) NOT NULL,
    created_at bigint NOT NULL,
    created_by bigint NOT NULL,
    updated_at bigint NOT NULL,
    updated_by bigint NOT NULL,
    PRIMARY KEY (id)
);
--
-- Table simulation_job indexs 
--
CREATE INDEX IF NOT EXISTS simulation_job_task_id_index ON simulation_job (task_id);
CREATE INDEX IF NOT EXISTS simulation_job_case_id_index ON simulation_job (case_id);
CREATE INDEX IF NOT EXISTS simulation_job_status_index ON simulation_job (status);
CREATE INDEX IF NOT EXISTS simulation_job_created_at_index ON simulation_job (created_at);
CREATE INDEX IF NOT EXISTS simulation_job_updated_at_index ON simulation_job (updated_at);
--
-- Table IF comments 
--
COMMENT ON COLUMN simulation_job.id IS 'Job ID标识';
COMMENT ON COLUMN simulation_job.task_id IS '仿真任务ID';
COMMENT ON COLUMN simulation_job.case_id IS '仿真case ID';
COMMENT ON COLUMN simulation_job.job_name IS '仿真Job名称';
COMMENT ON COLUMN simulation_job.service_name IS '仿真Job的Service名称';
COMMENT ON COLUMN simulation_job.middleware_name IS '仿真Job的Traefik的Middleware名称';
COMMENT ON COLUMN simulation_job.ingressroute_name IS '仿真Job的Traefik的Ingressroute名称';
COMMENT ON COLUMN simulation_job.status IS '仿真Job的状态: -1: 删除 1: 运行中 2: 成功 3: 失败';
COMMENT ON COLUMN simulation_job.desc IS '仿真Job的状态描述';
COMMENT ON COLUMN simulation_job.created_at IS '创建时间';
COMMENT ON COLUMN simulation_job.created_by IS '创建人员';
COMMENT ON COLUMN simulation_job.updated_at IS '修改时间';
COMMENT ON COLUMN simulation_job.updated_by IS '修改人员';
COMMENT ON TABLE simulation_job IS '仿真Job状态表';
--
-- Table structure for table vehicle_model_domain 
--
CREATE TABLE IF NOT EXISTS vehicle_model_domain (
    id bigint NOT NULL,
    company varchar(200) NOT NULL,
    model_id bigint NOT NULL,
    domain varchar(200) NOT NULL,
    status integer NOT NULL DEFAULT '0',
    tenant_id bigint NOT NULL,
    created_at bigint NOT NULL,
    created_by bigint NOT NULL,
    updated_at bigint NOT NULL,
    updated_by bigint NOT NULL,
    PRIMARY KEY (id)
);

CREATE INDEX IF NOT EXISTS vehicle_model_domain_model_id_index ON vehicle_model_domain (model_id);
CREATE INDEX IF NOT EXISTS vehicle_model_domain_status_index ON vehicle_model_domain (status);
CREATE INDEX IF NOT EXISTS vehicle_model_domain_tenant_id_index ON vehicle_model_domain (tenant_id);

--
-- Table vehicle_model_domain comments 
--
COMMENT ON COLUMN vehicle_model_domain.id IS '车企模型云服务域名映射ID';
COMMENT ON COLUMN vehicle_model_domain.company IS '车企名称';
COMMENT ON COLUMN vehicle_model_domain.model_id IS '车企模型ID';
COMMENT ON COLUMN vehicle_model_domain.domain IS '车企模型域名';
COMMENT ON COLUMN vehicle_model_domain.status IS '车企域名状态';
COMMENT ON COLUMN vehicle_model_domain.tenant_id IS '租户(车企信息)';
COMMENT ON COLUMN vehicle_model_domain.created_at IS '创建时间';
COMMENT ON COLUMN vehicle_model_domain.created_by IS '创建人员';
COMMENT ON COLUMN vehicle_model_domain.updated_at IS '修改时间';
COMMENT ON COLUMN vehicle_model_domain.updated_by IS '修改人员';
COMMENT ON TABLE vehicle_model_domain IS '车企模型云服务域名表';