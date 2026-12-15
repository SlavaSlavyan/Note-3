using System;

class Task01
{
    static void Main()
    {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        int count = 0, sum = 0;
        foreach (int n in arr)
        {
            if (n % 2 == 0) { count++; sum += n; }
        }
        Console.WriteLine($"Чётных чисел: {count}, сумма: {sum}");
    }
}
