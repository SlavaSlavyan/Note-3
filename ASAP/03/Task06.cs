using System;

class Task06
{
    static void Main()
    {
        int[,] m = { { 3, 7, 1 }, { 9, 2, 8 }, { 4, 6, 5 } };
        int max = m[0, 0];
        foreach (int x in m)
            if (x > max) max = x;
        Console.WriteLine("Максимальный элемент: " + max);
    }
}
