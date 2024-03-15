--
-- Table structure for table device_info
--

CREATE TABLE IF NOT EXISTS device_info
(
    id           bigint       NOT NULL,
    tenant_id    bigint       NOT NULL,
    symphony_id  varchar(100) DEFAULT NULL,
    device_type  bigint       NOT NULL,
    vehicle_ids  jsonb        NOT NULL,
    device_sn    varchar(150) DEFAULT NULL,
    extra_sn     varchar(100) NOT NULL,
    name         varchar(150) DEFAULT NULL,
    company      varchar(50)  NOT NULL,
    manufacturer varchar(50)  NOT NULL,
    model        varchar(50)  NOT NULL,
    attr         json         DEFAULT '{}'::json,
    description  varchar(200) NOT NULL,
    status       INT          DEFAULT 1,
    type_no integer NOT NULL,
    created_at   bigint       NOT NULL,
    created_by   bigint       NOT NULL,
    updated_at   bigint       NOT NULL,
    updated_by   bigint       NOT NULL,
    expired_at   bigint       NOT NULL,
    PRIMARY KEY (id)
);

--
-- Table device_info indexs
--

CREATE INDEX IF NOT EXISTS device_info_symphony_id_index ON device_info (symphony_id);
CREATE INDEX IF NOT EXISTS device_info_device_sn_index ON device_info (device_sn);
CREATE INDEX IF NOT EXISTS device_info_company_index ON device_info (company);
CREATE INDEX IF NOT EXISTS device_info_status_index ON device_info (status);
CREATE INDEX IF NOT EXISTS device_info_created_by_index ON device_info (created_by);
CREATE INDEX IF NOT EXISTS device_info_updated_by_index ON device_info (updated_by);
CREATE INDEX IF NOT EXISTS device_info_tenant_id_index ON device_info (tenant_id);
CREATE INDEX IF NOT EXISTS device_info_device_type_index ON device_info (device_type);
CREATE INDEX IF NOT EXISTS device_info_name_index ON device_info (name);

--
-- Table device_info comments
--

COMMENT ON COLUMN device_info.id IS '设备编号';
COMMENT ON COLUMN device_info.tenant_id IS '租户编号';
COMMENT ON COLUMN device_info.symphony_id IS 'symphony 设备编号';
COMMENT ON COLUMN device_info.device_type IS '设备类型';
COMMENT ON COLUMN device_info.extra_sn IS '设备其他编号, 对于车辆而言, 使用车牌信息';
COMMENT ON COLUMN device_info.company IS '公司名称';
COMMENT ON COLUMN device_info.manufacturer IS '设备制造商';
COMMENT ON COLUMN device_info.model IS '设备型号';
COMMENT ON COLUMN device_info.description IS '设备描述信息';
COMMENT ON COLUMN device_info.status IS '状态：-1 表示被删除、不可用, 0 表示编辑中（可以修改序列号等）, 1 表示使用中, 2 表示暂停使用（禁用）';
COMMENT ON COLUMN device_info.created_at IS '创建时间';
COMMENT ON COLUMN device_info.created_by IS '创建人员';
COMMENT ON COLUMN device_info.updated_at IS '修改时间';
COMMENT ON COLUMN device_info.updated_by IS '修改人员';
COMMENT ON COLUMN device_info.expired_at IS '过期时间';
COMMENT ON TABLE device_info IS '设备信息';

CREATE TABLE IF NOT EXISTS "electric_fence" (
    "id" int8 NOT NULL,
    "area_id" varchar(255) NOT NULL,
    "vehicle_ids" jsonb,
    "name" varchar(150) NOT NULL,
    "status" int4 NOT NULL,
    "created_at" int8 NOT NULL,
    "created_by" int8 NOT NULL,
    "updated_at" int8 NOT NULL,
    "updated_by" int8 NOT NULL,
    CONSTRAINT "electric_fence_pkey" PRIMARY KEY ("id")
);

COMMENT ON COLUMN "public"."electric_fence"."id" IS '电子围栏编号';
COMMENT ON COLUMN "public"."electric_fence"."area_id" IS '区域业务编号';
COMMENT ON COLUMN "public"."electric_fence"."vehicle_ids" IS '车辆业务编号';
COMMENT ON COLUMN "public"."electric_fence"."name" IS '围栏名';
COMMENT ON COLUMN "public"."electric_fence"."status" IS '状态';
COMMENT ON COLUMN "public"."electric_fence"."created_at" IS '创建时间';
COMMENT ON COLUMN "public"."electric_fence"."created_by" IS '创建人员';
COMMENT ON COLUMN "public"."electric_fence"."updated_at" IS '修改时间';
COMMENT ON COLUMN "public"."electric_fence"."updated_by" IS '修改人员';

ALTER TABLE device_state ADD COLUMN fault_status bigint DEFAULT 0;
COMMENT ON COLUMN device_state.fault_status IS '车辆异常状态';

