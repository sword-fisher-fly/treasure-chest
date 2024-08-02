#!/bin/bash

# 前置条件：安装 jq 命令行工具
if ! [ -x "$(command -v jq)" ]; then
  echo 'Error: jq is not installed.' >&2
  exit 1
fi

mkdir -p .env

kubectl -n app get secrets password-secrets -o json > .env/secrets.json

function get_value() {
    val=$(cat .env/secrets.json | jq ".data.$1")
    echo ${val//\"/} | base64 -d
}

rm -f .env/conf && touch .env/conf

{
  # postgres
  echo "POSTGRES_USERNAME=$(get_value "postgresql_root_username")"
  echo "POSTGRES_PASSWORD=$(get_value "postgresql_root_password")"

  # mysql
  echo "MYSQL_USERNAME=$(get_value "tidb_root_username")"
  echo "MYSQL_PASSWORD=$(get_value "tidb_root_password")"

  # kafka
  echo "KAFKA_USERNAME=$(get_value "kafka_admin_username")"
  echo "KAFKA_PASSWORD=$(get_value "kafka_admin_password")"

  # redis
  echo "REDIS_PASSWORD=$(get_value "redis_admin_password")"

  # zookeeper
  echo "ZOOKEEPER_USERNAME=$(get_value "zookeeper_admin_username")"
  echo "ZOOKEEPER_PASSWORD=$(get_value "zookeeper_admin_password")"

  # minio
  echo "MINIO_ACCESS_KEY=$(get_value "minio_admin_access_key")"
  echo "MINIO_SECRET_KEY=$(get_value "minio_admin_secret_key")"

  # osg
  echo "OSG_ACCESS_KEY=$(get_value "osg_signature_access_key")"
  echo "OSG_SECRET_KEY=$(get_value "osg_signature_secret_key")"
} >> .env/conf

# modify kafka reader group
# TODO
