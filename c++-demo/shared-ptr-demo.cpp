#include <iostream>
#include <memory>

class MyClass {
    public:
        MyClass() {}
        ~MyClass() {}
        void func() {
            std::cout << "Hello world!" << std::endl;
        }
};

int main() {
    // 1) fundemental usage of shared_ptr and make_shared for base type
    {
        std::shared_ptr<int> p1(new int(1));
        std::shared_ptr<int> p2 = p1;
        std::shared_ptr<int> p3;
        p3.reset(new int(1));
        std::shared_ptr<int> p4 = std::make_shared<int>(2);

        std::cout<< "std::shared_ptr<int> p4: " << *p4 << std::endl;
        if (p1) {
            std::cout << "p1 is not null" << std::endl;
        }

        std::cout<<"std::shared_ptr<int> p3, p3.reset(new int(1)), *p3.get(): " << *p3.get() << std::endl;

        int *p = p1.get();
        std::cout << *p << std::endl;
    }
    
    std::shared_ptr<MyClass> ptr = std::make_shared<MyClass>();
    std::cout<<"usage of make_shared on custom class function: ";
    ptr->func();

}