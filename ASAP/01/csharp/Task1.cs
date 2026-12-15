using System;

class Task1
{
    static void Main()
    {
        Console.Write("Введите возраст: ");
        int age = int.Parse(Console.ReadLine());

        if (age < 0)
            Console.WriteLine("Некорректный возраст.");
        else if (age < 6)
            Console.WriteLine("Цена билета: бесплатно");
        else if (age <= 17)
            Console.WriteLine("Цена билета: 300 руб.");
        else if (age <= 59)
            Console.WriteLine("Цена билета: 500 руб.");
        else
            Console.WriteLine("Цена билета: 250 руб.");
    }
}
