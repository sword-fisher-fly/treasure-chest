ALTER TABLE simulation_task ADD area_name varchar(100) DEFAULT NULL COMMENT '区域名称' AFTER predict_time_cost;
ALTER TABLE simulation_task ADD area varchar(500) DEFAULT NULL COMMENT '区域坐标' AFTER area_name;
ALTER TABLE simulation_task ADD case_start_time bigint NULL COMMENT '道路测试case开始时间' AFTER area;
ALTER TABLE simulation_task ADD case_end_time bigint NULL COMMENT '道路测试case结束时间' AFTER case_start_time;
ALTER TABLE simulation_task ADD log_path varchar(200) DEFAULT NULL COMMENT '道路测试case的仿真日志路径' AFTER case_end_time;
ALTER TABLE simulation_task ADD test_mileage double DEFAULT NULL COMMENT '道路测试里程' AFTER case_end_time;
ALTER TABLE simulation_task ADD approval_status int DEFAULT 0 COMMENT '审批状态' AFTER is_analysized;


ALTER TABLE simulation_case_result ADD case_seq_no int DEFAULT NULL COMMENT '道路测试case的顺序编号' AFTER pre_case_time;
ALTER TABLE simulation_case_result ADD is_transitive_case int DEFAULT 0 COMMENT '道路测试case是否为过度case' AFTER case_seq_no;
ALTER TABLE simulation_case_result ADD cross_id bigint DEFAULT 0 COMMENT '路口ID(对应crossNo)' AFTER device_id;
ALTER TABLE simulation_case_result ADD cross_type int DEFAULT 0 COMMENT '路口类型' AFTER cross_name;




