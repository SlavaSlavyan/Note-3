using System;

class Task03
{
    static void Main()
    {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        int max1 = int.MinValue, max2 = int.MinValue;
        foreach (int n in arr)
        {
            if (n > max1) { max2 = max1; max1 = n; }
            else if (n > max2) { max2 = n; }
        }
        Console.WriteLine($"Два максимальных числа: {max1} и {max2}");
    }
}
