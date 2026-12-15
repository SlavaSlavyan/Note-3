using System;

class Task3
{
    static void Main()
    {
        int score = 0;
        string ans;

        Console.WriteLine("Вопрос 1: Какая планета ближайшая к Солнцу?\n1) Венера  2) Меркурий  3) Марс");
        ans = Console.ReadLine()?.Trim();
        if (ans == "2") { score++; Console.WriteLine("Верно!\n"); } else Console.WriteLine("Неверно!\n");

        Console.WriteLine("Вопрос 2: Сколько бит в одном байте?\n1) 4  2) 8  3) 16");
        ans = Console.ReadLine()?.Trim();
        if (ans == "2") { score++; Console.WriteLine("Верно!\n"); } else Console.WriteLine("Неверно!\n");

        Console.WriteLine("Вопрос 3: Какой язык используется для стилей веб-страниц?\n1) HTML  2) CSS  3) SQL");
        ans = Console.ReadLine()?.Trim();
        if (ans == "2") { score++; Console.WriteLine("Верно!\n"); } else Console.WriteLine("Неверно!\n");

        Console.WriteLine("Вопрос 4: Чему равно 2^10?\n1) 512  2) 1000  3) 1024");
        ans = Console.ReadLine()?.Trim();
        if (ans == "3") { score++; Console.WriteLine("Верно!\n"); } else Console.WriteLine("Неверно!\n");

        Console.WriteLine("Вопрос 5: Столица Японии?\n1) Токио  2) Сеул  3) Пекин");
        ans = Console.ReadLine()?.Trim();
        if (ans == "1") { score++; Console.WriteLine("Верно!\n"); } else Console.WriteLine("Неверно!\n");

        Console.WriteLine("Вопрос 6: Какой тип данных хранит true/false?\n1) int  2) bool  3) string");
        ans = Console.ReadLine()?.Trim();
        if (ans == "2") { score++; Console.WriteLine("Верно!\n"); } else Console.WriteLine("Неверно!\n");

        Console.WriteLine("Вопрос 7: Сколько дней в високосном году?\n1) 365  2) 366  3) 364");
        ans = Console.ReadLine()?.Trim();
        if (ans == "2") { score++; Console.WriteLine("Верно!\n"); } else Console.WriteLine("Неверно!\n");

        int grade = score == 7 ? 5 : (score >= 5 ? 4 : (score >= 3 ? 3 : 2));
        Console.WriteLine($"Правильных ответов: {score} из 7. Ваша оценка: {grade}");
    }
}
