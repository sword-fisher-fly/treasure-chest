.PHONY: shared-ptr-demo bind-demo function-demo move-demo

all: const-demo shared-ptr-demo bind-demo function-demo move-demo

shared-ptr-demo:
	g++ shared-ptr-demo.cpp -o ./bin/shared-ptr-demo -std=c++11

bind-demo:
	g++ bind-demo.cpp -o ./bin/bind-demo -std=c++11

function-demo:
	g++ function-demo.cpp -o ./bin/function-demo -std=c++11

move-demo:
	g++ move-demo.cpp -o ./bin/move-demo -std=c++14
	
const-demo:
	g++ const-demo.cpp -o ./bin/const-demo -std=c++14

.PHONY: clean

clean:
	rm -rf bin/
