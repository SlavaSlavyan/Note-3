#include <iostream>
using namespace std;

int main() {
    int age;
    cout << "Введите возраст: ";
    cin >> age;

    if (age < 0)
        cout << "Некорректный возраст." << endl;
    else if (age < 6)
        cout << "Цена билета: бесплатно" << endl;
    else if (age <= 17)
        cout << "Цена билета: 300 руб." << endl;
    else if (age <= 59)
        cout << "Цена билета: 500 руб." << endl;
    else
        cout << "Цена билета: 250 руб." << endl;

    return 0;
}
