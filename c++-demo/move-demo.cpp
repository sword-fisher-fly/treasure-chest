// https://zhuanlan.zhihu.com/p/256239799

#include <iostream>
#include <string>
#include <vector>

/*
C++11的标准库 <utility> 提供了一个非常有用的函数 std::move()，
std::move() 函数将一个左值强制转化为右值引用，以用于移动语义。

移动语义，允许直接转移对象的资产和属性的所有权，而在参数为右值时无需复制它们。

换一种说法就是，std::move() 将对象的状态或者所有权从一个对象转移到另一个对象，只是转移，没有内存的搬迁或者内存拷贝。

因此，通过std::move()，可以避免不必要的拷贝操作。
*/

// using namespace std;

int main() {
    std::string str = "hello";
    std::cout << "before str: " << str << std::endl;

    std::vector<std::string> vstr;
    vstr.emplace_back(std::move(str));

    std::cout << "after str: " << str << std::endl;

    for(auto v: vstr) {
        printf("==============\n");
        std::cout << "raw format: " << v << std::endl;
        std::cout << "c_str format: " << v.c_str() << std::endl;
    }

    return 0;
}