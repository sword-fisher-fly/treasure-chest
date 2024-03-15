# mysql2postgre

### 表结构转换 transform.py，以转换 app_device 数据库为例

1. portforward MySQL server 到本地
   
   ```bash
   nohup kubectl -n infra port-forward service/mysql-primary 3306:3306 &
   ```

2. 使用 mysqldump 生成数据库表结构文件
   
   ```bash
   mysqldump -h 127.0.0.1 -P 3306 -uroot -p9N0UJ-XNTH --no-create-db --skip-quote-names --skip-add-drop-table --skip-add-locks --skip-comments --skip-disable-keys --compact --skip-set-charset --ignore-table app_video.schema_migrations --no-set-names --no-data --databases app_device > ../sql/app_device_schema.sql

   # 参数描述：
   # no-create-db: 只导出数据，而不添加CREATE DATABASE 语句
   # skip-quote-names: 不使用（`）引起表和列名
   # skip-add-drop-table: 取消每个数据表创建之前添加drop数据表语句
   # skip-add-locks： 取消在每个表导出之前增加LOCK TABLES并且之后UNLOCK TABLE语句
   # skip-comments: 取消附加注释信息
   # skip-disable-keys: 取消对每个表使用/*!40000 ALTER TABLE tbl_name DISABLE KEYS */;和/*!40000 ALTER TABLE tbl_name ENABLE KEYS */;
   # compact: 导出更少的输出信息(用于调试)，去掉注释和头尾等结构
   # skip-set-charset: 不添加'SET NAMES  default_character_set'
   # ignore-table: 不导出指定表
   # no-data: 不导出任何数据，只导出数据库表结构
   # no-create-info: 只导出数据，而不添加CREATE TABLE 语句
   ```

3. 执行 SQL 转换脚本 `transform.py`
   
   ```bash
   python transform.py --file ../sql/app_device_schema.sql
   ```

4. 转换用例

  * MySQL
  
  ```SQL
  DROP TABLE IF EXISTS `device_type`;
  /*!40101 SET @saved_cs_client     = @@character_set_client */;
  /*!50503 SET character_set_client = utf8mb4 */;
  CREATE TABLE `device_type` (
    `id` bigint NOT NULL COMMENT '设备类型编号',
    `parent_id` bigint NOT NULL COMMENT ' 父类目编号，一级类目为 0',
    `path_code` varchar(100) NOT NULL COMMENT ' 类目路径码 ',
    `level` int NOT NULL COMMENT ' 类目等级 ',
    `name` varchar(50) NOT NULL COMMENT ' 设备类目名称 ',
    `description` varchar(200) NOT NULL COMMENT ' 设备类型描述 ',
    `status` int NOT NULL COMMENT ' 状态：-1 表示被删除，0 表示编辑中，1 表示使用中 ',
    `created_at` bigint NOT NULL COMMENT '创建时间',
    `created_by` bigint NOT NULL COMMENT '创建人员',
    `updated_at` bigint NOT NULL COMMENT '修改时间',
    `updated_by` bigint NOT NULL COMMENT '修改人员',
    PRIMARY KEY (`id`),
    KEY `device_type_parent_index` (`parent_id`),
    KEY `device_type_level_index` (`level`),
    KEY `device_type_status_index` (`status`),
    KEY `device_type_created_by_index` (`created_by`),
    KEY `device_type_updated_by_index` (`updated_by`),
    KEY `device_type_path_code_index` (`path_code`)
  ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 COMMENT='设备类型';
  ```

  * PostgreSQL
  
  ```SQL
  --
  -- Table structure for table device_type
  --
  DROP TABLE IF EXISTS device_type;
  CREATE TABLE device_type (
    id bigint NOT NULL,
    parent_id bigint NOT NULL,
    path_code varchar(100) NOT NULL,
    level integer NOT NULL,
    name varchar(50) NOT NULL,
    description varchar(200) NOT NULL,
    status integer NOT NULL,
    created_at bigint NOT NULL,
    created_by bigint NOT NULL,
    updated_at bigint NOT NULL,
    updated_by bigint NOT NULL,
    PRIMARY KEY (id)
  );
  --
  -- Table device_type indexs 
  --
  CREATE INDEX device_type_parent_id_index ON device_type (parent_id);
  CREATE INDEX device_type_level_index ON device_type (level);
  CREATE INDEX device_type_status_index ON device_type (status);
  CREATE INDEX device_type_created_by_index ON device_type (created_by);
  CREATE INDEX device_type_updated_by_index ON device_type (updated_by);
  CREATE INDEX device_type_path_code_index ON device_type (path_code);
  --
  -- Table device_type comments 
  --
  COMMENT ON COLUMN device_type.id IS '设备类型编号';
  COMMENT ON COLUMN device_type.parent_id IS ' 父类目编号, 一级类目为 0';
  COMMENT ON COLUMN device_type.path_code IS ' 类目路径码 ';
  COMMENT ON COLUMN device_type.level IS ' 类目等级 ';
  COMMENT ON COLUMN device_type.name IS ' 设备类目名称 ';
  COMMENT ON COLUMN device_type.description IS ' 设备类型描述 ';
  COMMENT ON COLUMN device_type.status IS ' 状态：-1 表示被删除, 0 表示编辑中, 1 表示使用中 ';
  COMMENT ON COLUMN device_type.created_at IS '创建时间';
  COMMENT ON COLUMN device_type.created_by IS '创建人员';
  COMMENT ON COLUMN device_type.updated_at IS '修改时间';
  COMMENT ON COLUMN device_type.updated_by IS '修改人员';
  COMMENT ON TABLE device_type IS '设备类型';
  ```

### 数据迁移，以迁移 app_device 数据库为例

1. portforward MySQL server 到本地
   
   ```bash
   nohup kubectl -n infra port-forward service/mysql-primary 3306:3306 &
   ```
   
2. 使用 mysqldump 生成数据库数据文件
   
   ```bash
   mysqldump -h 127.0.0.1 -P 3306 -uroot -p9N0UJ-XNTH --no-create-db --skip-quote-names --skip-add-drop-table --skip-add-locks --skip-comments --skip-disable-keys --compact --skip-set-charset --ignore-table app_video.schema_migrations --no-set-names  --no-create-info --databases app_device > ../sql/app_device_data.sql
   ```

3. 使用 vscode 打开 sql 文件
   ```bash
   # 1. 去掉第一行 `USE app_device`
   # 2. 全文替换 `\"` -> `"`
   ```

5. portforward postgresql 到本地

   ```bash
   nohup kubectl -n infra port-forward service/postgresql 5432:5432 &
   ```

4. 准备好 postgresql 容器

   ```bash
   docker run -it -e POSTGRES_USER=root -e POSTGRES_PASSWORD=root -p 54321:5432 -v /data/postgresql/data:/var/lib/postgresql/data -v /home/SENSETIME/liyonghua/Desktop/project/go/beacon/tool/sql:/data --net="host" --entrypoint bash --name postgresql postgres

   # 如果容器已经存在并且运行，则执行
   docker exec -it postgresql bash
   ```

6. 在 postgresql 容器中执行命令
   
   ```bash
   psql -h 127.0.0.1 -p 5432 -U postgres -W -d app_device -f /data/app_device_data.sql
   ```