#! /bin/bash

set -e

CURRENT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" &> /dev/null && pwd)"
VALUES_DIR="$CURRENT_DIR/../values"
HELM_GEN_DIR="$CURRENT_DIR/../helm_generated"
TEST_DIR="$CURRENT_DIR/../../test"

env_name=${ENV_NAME:-dev}
namespace=${NAMESPACE:-app}

dry_run=${DRY_RUN:-1}
from_local=${FROM_LOCAL:-1}
chart_version=${CHART_VERSION}

shopt -s nullglob; shopt -s nocaseglob

for value_dir in "$VALUES_DIR"/*; do
  project_name=${value_dir##*/}

  for value_file in "$value_dir"/*."$env_name".{yml,yaml}; do
      if [ -z $value_file ]; then continue; fi

      release_name=$(echo $value_file | awk -F '.' '{print tolower($(NF-2))}')
      if [ $release_name == "default" ]; then
          deploy_name=$project_name
      else
          deploy_name=$project_name-$release_name
      fi

      helm_cmd_prefix="helm template"
      helm_cmd_suffix="--debug --dry-run > $TEST_DIR/$deploy_name-install.yml"
      if [ $dry_run -eq 0 ]; then
          helm_cmd_prefix="helm upgrade --install"
          helm_cmd_suffix=""
      fi

      helm_chart=$HELM_GEN_DIR/$project_name
      if [ $from_local -eq 0 ]; then
          helm_chart=magnet/$project_name
      fi

      helm_chart_version=""
      if [ ! -z $chart_version ]; then
          helm_chart_version="--version $chart_version"
      fi

      bash -c "$helm_cmd_prefix -n $namespace $deploy_name $helm_chart $helm_chart_version -f $value_file $helm_cmd_suffix"
  done
done

shopt -u nullglob; shopt -s nocaseglob