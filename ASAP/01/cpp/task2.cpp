#include <iostream>
using namespace std;

int main() {
    int day, month, year;
    cout << "Введите день, месяц, год: ";
    cin >> day >> month >> year;

    bool isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    int daysInMonth[] = {0, 31, isLeap ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

    if (year >= 1 && month >= 1 && month <= 12 && day >= 1 && day <= daysInMonth[month]) {
        cout << "Такая дата существует." << endl;
    } else {
        cout << "Такой даты не существует." << endl;
    }
    return 0;
}
