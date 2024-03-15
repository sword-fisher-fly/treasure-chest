# 关系型数据库

## 基础操作

|                              | mysql                                                     | postgres                                                                                                                           |
| ---------------------------- | --------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| 连接数据库                   | mysql -h 10.233.43.234 -P 4000 -uroot -pdnUCMAx4i54eIMl   | psql -h 127.0.0.1 -U postgres -d fengdos -p 5432<br />或者<br />psql postgresql://root:7Go8smkCM54br5L@10.4.196.107:30032/app_user |
| 查看数据库列表               | show databases;                                           | \l                                                                                                                                 |
| 列出数据库的名字及字符集编码 |                                                           | \l+                                                                                                                                |
| 选择数据库                   | use `<db_name>;`                                        | \c `<db_name>`                                                                                                                   |
| 查看数据库所有表             | show tables;                                              | \dt                                                                                                                                |
| 查看数据表结构               | describe task_info;                                       | \d `<table_name>`                                                                                                                |
| 创建数据库                   |                                                           |                                                                                                                                    |
| 创建数据表                   | source /home/SENSETIME/dingximing/tool/sql/app_mining.sql |                                                                                                                                    |
| 新增数据表项                 |                                                           |                                                                                                                                    |
| 删除数据表项                 |                                                           |                                                                                                                                    |
| 修改数据表项                 |                                                           |                                                                                                                                    |
| 创建数据记录                 |                                                           |                                                                                                                                    |
| 查询数据记录                 |                                                           |                                                                                                                                    |
| 更新数据记录                 |                                                           |                                                                                                                                    |
| 删除数据记录                 |                                                           |                                                                                                                                    |
| 显示字符集                   |                                                           | \encoding                                                                                                                          |
| 设置字符集                   |                                                           | \encoding utf-8                                                                                                                    |
| 显示客户端字符集             |                                                           | show client_encoding                                                                                                               |
| 显示服务端字符集             |                                                           | show server_encoding                                                                                                               |

## 系统操作

|                          | mysql | postgres          |
| ------------------------ | ----- | ----------------- |
| 查看版本                 |       |                   |
| 创建用户                 |       |                   |
| 授予用户权限             |       |                   |
| 查看用户权限             |       |                   |
| 撤销用户权限             |       |                   |
| 显示所有用户             |       | \du               |
| 显示当前数据库和连接信息 |       | \conninfo         |
| 进入记事本编辑SQL状态    |       | \e                |
| 查看索引                 |       | \di               |
| 查看view列表             |       | \dv               |
| 查看所有存储过程         |       | \df               |
| 查看某一个存储过程       |       | \df `<name>`    |
| 查看版本                 |       | select version(); |
| 导入SQL                  |       | \i `<xxx.sql>`  |
|                          |       |                   |
|                          |       |                   |

### [导出Schema](./mysql/mysql2postgre)
```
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

### [导出数据](./mysql/mysql2postgre/README.md)
```
mysqldump -h 127.0.0.1 -P 3306 -uroot -p9N0UJ-XNTH --no-create-db --skip-quote-names --skip-add-drop-table --skip-add-locks --skip-comments --skip-disable-keys --compact --skip-set-charset --ignore-table app_video.schema_migrations --no-set-names  --no-create-info --databases app_device > ../sql/app_device_data.sql
```

## 备份与恢复

|            | mysql | postgres |
| ---------- | ----- | -------- |
| 备份数据库 |       |          |
| 恢复数据库 |       |          |

## 架构设计
https://www.jianshu.com/p/4f640003027e



# NoSQL


# 大数据

boltDB、levelDB
