--
-- Table structure for table device_task
--
CREATE TABLE IF NOT EXISTS device_task (
  id bigint NOT NULL,
  device_id bigint NOT NULL,
  task_id bigint NOT NULL,
  device_slot bigint NOT NULL,
  status smallint NOT NULL,
  created_at bigint NOT NULL,
  updated_at bigint,
  PRIMARY KEY (id)
);
--
-- Table device_task indexs 
--
CREATE INDEX IF NOT EXISTS device_task_device_id_index ON device_task (device_id);
CREATE INDEX IF NOT EXISTS device_task_task_id_index ON device_task (task_id);
CREATE INDEX IF NOT EXISTS device_task_device_slot_index ON device_task (device_slot);

--
-- Table device_task comments 
--
COMMENT ON COLUMN device_task.id IS '挖掘设备/任务映射编号';
COMMENT ON COLUMN device_task.device_id IS '挖掘设备ID';
COMMENT ON COLUMN device_task.task_id IS '挖掘管理服务任务ID';
COMMENT ON COLUMN device_task.device_slot IS '挖掘任务分配槽';
COMMENT ON COLUMN device_task.status IS '状态: 1:开启 2:停用';
COMMENT ON COLUMN device_task.created_at IS '创建时间';
COMMENT ON COLUMN device_task.updated_at IS '更新时间';

COMMENT ON TABLE device_task IS '挖掘设备/任务映射表';

CREATE TABLE IF NOT EXISTS task_info (
  id bigint NOT NULL,
  device_id bigint NOT NULL,
  task_id bigint NOT NULL,
  start_time bigint NOT NULL,
  end_time bigint NOT NULL,
  status smallint NOT NULL,
  progress double precision,
  path varchar(200) NOT NULL,
  fault_reason varchar(500),
  created_at bigint NOT NULL,
  updated_at bigint NOT NULL,
  PRIMARY KEY (id)
);

CREATE INDEX IF NOT EXISTS task_info_device_id_index ON task_info (device_id);
CREATE INDEX IF NOT EXISTS task_info_task_id_index ON task_info (task_id);
CREATE INDEX IF NOT EXISTS task_info_start_time_index ON task_info (start_time);
CREATE INDEX IF NOT EXISTS task_info_end_time_index ON task_info (end_time);
CREATE INDEX IF NOT EXISTS task_info_status_index ON task_info (status);
CREATE INDEX IF NOT EXISTS task_info_path_index ON task_info (path);


COMMENT ON COLUMN task_info.id IS '执行任务ID';
COMMENT ON COLUMN task_info.device_id IS '挖掘设备ID';
COMMENT ON COLUMN task_info.task_id IS '挖掘管理服务任务ID';
COMMENT ON COLUMN task_info.start_time IS '挖掘数据的开始时间';
COMMENT ON COLUMN task_info.end_time IS '挖掘数据的结束时间';
COMMENT ON COLUMN task_info.status IS '挖掘状态 0:下载中 1:已下载 2:已通知 3:已挖掘 4:已上传 5:正常完成 6: 失败';
COMMENT ON COLUMN task_info.progress IS '挖掘任务进度';
COMMENT ON COLUMN task_info.path IS 'oss保存路径';
COMMENT ON COLUMN task_info.fault_reason IS '挖掘失败原因';
COMMENT ON COLUMN task_info.created_at IS '创建时间';
COMMENT ON COLUMN task_info.updated_at IS '更新时间';

COMMENT ON TABLE task_info IS '挖掘任务信息表';
