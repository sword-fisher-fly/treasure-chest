#!/bin/sh

image=protoc-tools:3.13.0-r2
tmp_file=x-protoc.sh

module=gitlab.senseauto.com/beacon/app/common-go

cat << EOF > $tmp_file
#!/bin/sh

for fn in \$(ls error/*.proto); do
    echo \$fn
	protoc -I/usr/include -I. \
		--go_out=. --go_opt=paths=source_relative \
        --go-grpc_out=. --go-grpc_opt=paths=source_relative \
        \$fn
done

for fn in \$(ls server/pb/*.proto); do
    echo \$fn
	protoc -I/usr/include -I. \
		--go_out=. --go_opt=paths=source_relative \
        --go-grpc_out=. --go-grpc_opt=paths=source_relative \
        \$fn
    protoc -I/usr/include -I. \
		--grpc-gateway_out=. --grpc-gateway_opt=module=$module,logtostderr=true \
        \$fn
done
EOF

chmod +x $tmp_file
docker run -it --rm -v $PWD:/tmp/${module} -w /tmp/${module} $image ./$tmp_file
rm $tmp_file