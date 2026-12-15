#include <iostream>
using namespace std;

int main() {
    int score = 0, ans;

    cout << "Вопрос 1: Какая планета ближайшая к Солнцу?\n1) Венера  2) Меркурий  3) Марс\nОтвет: ";
    cin >> ans;
    if (ans == 2) { score++; cout << "Верно!\n\n"; } else cout << "Неверно!\n\n";

    cout << "Вопрос 2: Сколько бит в одном байте?\n1) 4  2) 8  3) 16\nОтвет: ";
    cin >> ans;
    if (ans == 2) { score++; cout << "Верно!\n\n"; } else cout << "Неверно!\n\n";

    cout << "Вопрос 3: Какой язык используется для стилей веб-страниц?\n1) HTML  2) CSS  3) SQL\nОтвет: ";
    cin >> ans;
    if (ans == 2) { score++; cout << "Верно!\n\n"; } else cout << "Неверно!\n\n";

    cout << "Вопрос 4: Чему равно 2^10?\n1) 512  2) 1000  3) 1024\nОтвет: ";
    cin >> ans;
    if (ans == 3) { score++; cout << "Верно!\n\n"; } else cout << "Неверно!\n\n";

    cout << "Вопрос 5: Столица Японии?\n1) Токио  2) Сеул  3) Пекин\nОтвет: ";
    cin >> ans;
    if (ans == 1) { score++; cout << "Верно!\n\n"; } else cout << "Неверно!\n\n";

    cout << "Вопрос 6: Какой тип данных хранит true/false?\n1) int  2) bool  3) string\nОтвет: ";
    cin >> ans;
    if (ans == 2) { score++; cout << "Верно!\n\n"; } else cout << "Неверно!\n\n";

    cout << "Вопрос 7: Сколько дней в високосном году?\n1) 365  2) 366  3) 364\nОтвет: ";
    cin >> ans;
    if (ans == 2) { score++; cout << "Верно!\n\n"; } else cout << "Неверно!\n\n";

    int grade = (score == 7) ? 5 : (score >= 5 ? 4 : (score >= 3 ? 3 : 2));
    cout << "Правильных ответов: " << score << " из 7. Ваша оценка: " << grade << endl;
    return 0;
}
