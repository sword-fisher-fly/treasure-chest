#include <iostream>
#include <memory>
#include <functional>
#include <vector>
#include <algorithm>

using namespace std::placeholders;
using namespace std;

class A {
public:
    void print(int n1, int n2, int n3)
    {
        cout << n1 << " " << n2 << " " << n3 << endl;
    }
};

void fun1(int n1, int n2, int n3)
{
    cout << n1 << " " << n2 << " " << n3 << endl;
}

int main()
{
    // 1) bind普通函数
    //原fun1接受三个参数，其中绑定了2个，第三个参数由新的可调用对象指定  
    auto f1 = bind(fun1, 11, 22, _1); 
    f1(33);     

    // 2）bind普通函数,对调占位参数
    //_1表示这个位置是新的可调用对象的第一个参数的位置
    //_2表示这个位置是新的可调用对象的第二个参数的位置  
    auto f2 = bind(fun1, _2, 22, _1);
    f2(44,55);

    // 3）bind 类成员函数
    A a;
    //类成员函数需要绑定该类的this指针  
    auto f3 = bind(&A::print, &a, _2, 22, _1);
    f3(44,55);  

    // 4）bind组合函数 https://zhuanlan.zhihu.com/p/354765449
    auto f_and = std::bind(std::logical_and<bool>(),
        std::bind(std::greater<int>(), _1, 5),
        std::bind(std::less_equal<int>(), _1, 10)); 

    std::vector<int> coll = {1,2,3,4,5,6,7,8,9,10,11}; 
    int count = std::count_if(coll.begin(), coll.end(), f_and);
    std::cout << "Count of the items in coll: "<< count << std::endl;                                                                                                                 
}