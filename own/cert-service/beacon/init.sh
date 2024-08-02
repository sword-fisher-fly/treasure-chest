#! /bin/sh

cmd="$1"

migrate_tool="migrate"
migrate_source="file://migrations"

m_mysql_address=${MYSQL_ADDRESS:-mysql-primary.infra.svc.cluster.local:3306}
m_mysql_username=${MYSQL_USERNAME:-root}
m_mysql_password=${MYSQL_PASSWORD:-root}
m_mysql_database=${MYSQL_DATABASE:-app_cert}

m_dbconf_path=${DBCONF_PATH:-conf}
m_signconf_path=${SIGNCONF_PATH:-conf}

function exec_migrate_mysql() {
  echo "migrating for mysql, address: $m_mysql_address, database: $m_mysql_database"

  m_mysql_url="mysql://$m_mysql_username:$m_mysql_password@tcp($m_mysql_address)/$m_mysql_database?parseTime=true"
  "$migrate_tool" -source="$migrate_source/mysql" -database="$m_mysql_url" up || exit 1
}

function exec_migrate() {
  echo "Migrating database schema..."

  exec_migrate_mysql

  echo "Migrating database schema...Done"
}

function exec_dbconf() {
  echo "Generate dbconf file..."

  mkdir -p "$m_dbconf_path"
  m_mysql_url="$m_mysql_username:$m_mysql_password@tcp($m_mysql_address)/$m_mysql_database?parseTime=true"
  echo "{\"driver\":\"mysql\",\"data_source\":\"$m_mysql_url\"}" > "$m_dbconf_path/dbconf.json"

  echo "Generate dbconf file...Done"
}

function exec_signconf() {
  echo "Generate sign profile config ..."
  mkdir -p "$m_signconf_path"
  cat > "${m_signconf_path}"/signconf.json << EOF
{
	"signing": {
		"profiles": {
			"temporary-5m": {
				"usages": ["server auth", "client auth"],
				"expiry": "5m"	
			},
			"temporary-10m": {
				"usages": ["server auth", "client auth"],
				"expiry": "10m"	
			},
			"temporary-25h": {
				"usages": ["server auth", "client auth"],
				"expiry": "25h"	
			},
			"temporary-50h": {
				"usages": ["server auth", "client auth"],
				"expiry": "50h"	
			},
			"five-years": {
				"usages": ["server auth", "client auth"],
				"expiry": "43800h"
			},
			"ten-years": {
				"usages": ["server auth", "client auth"],
				"expiry": "87600h"
			}
		}
	}
}
EOF
  echo "Generate sign profile config file...Done"
}

echo "Init script for cert-service"
case "$cmd" in
  migrate) echo "Running migrate..."
    exec_migrate
    ;;
  dbconf) echo "Config db file..."
    exec_dbconf
    ;;
  signconf) echo "Config sign profile file..."
    exec_signconf
    ;;
  *) echo "Unknown command: $cmd"
   exit 1
    ;;
esac

