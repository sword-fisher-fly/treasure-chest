#!/bin/bash

image=registry.sensetime.com/beacon/tool/protoc-tools:21.12-v0.10.1-v2.7.3
tmp_file=x-protoc.sh

module=gitlab.senseauto.com/beacon/app/proto
pb_dir=$1

cat <<EOF >$tmp_file
#!/bin/bash
set -e

if [ -d api/$pb_dir ]; then
  rm -rf api/$pb_dir
fi

if [ -d java/$pb_dir ]; then
  rm -rf java/$pb_dir
fi

cd pb/
for fn in \$(find ./$pb_dir -type f -name '*.proto'); do
  echo \$fn
  protoc -I/usr/include -I. \
    --go_out=../ --go_opt=module=$module \
    --go-grpc_out=../ --go-grpc_opt=module=$module \
    --grpc-gateway_out=../ --grpc-gateway_opt=module=$module,logtostderr=true,allow_delete_body=true \
    --openapiv2_out=. --openapiv2_opt=logtostderr=true,json_names_for_fields=false,allow_delete_body=true  \
    --validate_out="lang=go,module=$module:.." \
    \$fn || exit 1
done

services_use_json_names_for_fields=(v2x-device v2x-auth-center event-push-service)
mkdir -p ../java
cp -r ../java-template/.m2 ../java/.m2
cp ../java-template/pom/parent-pom.xml ../java/pom.xml
for fn in \$(find ./$pb_dir -type f -name '*.proto'); do
  echo \$fn
  if ! grep -q "java_package" "\$fn"; then
      continue
  fi

  pb_proj=\$(dirname "\${fn#./}")

  # / 替换为 -
  if [[ \$pb_proj == *"/"* ]]; then
    pb_proj=\${pb_proj//\//-}
  fi

  java_dir=../java/\$pb_proj/src/main/java

  # 假设现在pb_proj就单层目录
  if [ ! -d  "../java/\$pb_proj" ]; then
    mkdir -p \$java_dir

    cp -r ../java-template/project/. ../java/\$pb_proj
    if [ -e  "../java-template/pom/\$pb_proj/pom.xml" ]; then
       cp ../java-template/pom/\$pb_proj/pom.xml ../java/\$pb_proj/pom.xml
    fi
    sed -i'' -e "s|{{java_proj}}|\$pb_proj|g" ../java/\$pb_proj/pom.xml
  fi

  # if disabled, the original proto name will be used for generating OpenAPI definitions
  json_names_for_fields=false
  folder_name=$(basename "\$pb_proj")
  for service in \${services_use_json_names_for_fields[*]}; do
     if [ \$folder_name = \$service ]; then
        json_names_for_fields=true
     fi
  done

  protoc -I/usr/include -I. \
    --java_out=\$java_dir \
    --plugin=protoc-gen-grpc-java=/usr/local/bin/protoc-gen-grpc-java-1.51.0-linux-x86_64.exe \
    --grpc-java_out=\$java_dir \
    --openapiv2_out=. --openapiv2_opt=logtostderr=true,json_names_for_fields=\$json_names_for_fields,allow_delete_body=true,disable_default_errors=true  \
    --validate_out=lang=java:\$java_dir \
    \$fn || exit 1
done
# resolve protoc-gen-validate compile error
cp -r ../java-template/common ../java/
EOF

chmod +x $tmp_file
docker run -it --rm -v "$PWD":/tmp/${module} -w /tmp/${module} $image ./$tmp_file
rm $tmp_file
