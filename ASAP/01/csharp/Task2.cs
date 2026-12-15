using System;

class Task2
{
    static void Main()
    {
        Console.Write("Введите день: ");
        int day = int.Parse(Console.ReadLine());
        Console.Write("Введите месяц: ");
        int month = int.Parse(Console.ReadLine());
        Console.Write("Введите год: ");
        int year = int.Parse(Console.ReadLine());

        bool isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        bool valid = true;

        if (year < 1 || month < 1 || month > 12 || day < 1)
        {
            valid = false;
        }
        else
        {
            int[] daysInMonth = { 0, 31, isLeap ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
            if (day > daysInMonth[month])
                valid = false;
        }

        Console.WriteLine(valid ? "Такая дата существует." : "Такой даты не существует.");
    }
}
