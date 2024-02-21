#include<iostream>

using namespace std;

class A {
    private: 
        int data;
    public:
        A(int num): data(num) {}
        ~A() {};

        int& get_data() {
            std::cout << "--- DEBUG int& get_data() is called ---" << std::endl;
            return data;
        }

        int get_data() const {
            std::cout << "--- DEBUG int get_data() const is called ---" << std::endl;
            return data;
        }
};

int main() {
    const A a(1);
    std::cout << "const a, a.get_data(): \n"<<a.get_data()<<std::endl;

    A a2(2);
    std::cout << "non-const a2, a2.get_data(): \n" << a2.get_data() << std::endl;

    return 0;
}