simcase-business-service:
	sh gen-pb.sh simcase-business-service
	cd pb/simcase-business-service &&\
		go-swagger-merger -o swagger.yaml $$(\ls *.swagger.json) &&\
		yq swagger.yaml -ojson > swagger.json
	sudo chown -R $$(id -u):$$(id -g) pb/simcase-business-service
	sudo chown -R $$(id -u):$$(id -g) api/simcase-business-service

statistics-service:
	sh gen-pb.sh statistics-service
	cd pb/statistics-service &&\
		go-swagger-merger -o swagger.yaml $$(\ls *.swagger.json) &&\
		yq swagger.yaml -ojson > swagger.json
	sudo chown -R $$(id -u):$$(id -g) pb/statistics-service
	sudo chown -R $$(id -u):$$(id -g) api/statistics-service