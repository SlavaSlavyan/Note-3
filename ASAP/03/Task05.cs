using System;

class Task05
{
    static void Main()
    {
        int[,] m = { { 3, 7, 1 }, { 9, 2, 8 }, { 4, 6, 5 } };
        int sum = 0;
        foreach (int x in m) sum += x;
        Console.WriteLine("Сумма элементов: " + sum);
    }
}
