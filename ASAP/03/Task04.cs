using System;

class Task04
{
    static void Main()
    {
        int[] arr = new int[7];
        Console.WriteLine("Введите 7 чисел:");
        for (int i = 0; i < 7; i++)
            arr[i] = int.Parse(Console.ReadLine());

        bool isPal = true;
        for (int i = 0; i < arr.Length / 2; i++)
        {
            if (arr[i] != arr[arr.Length - 1 - i]) { isPal = false; break; }
        }
        Console.WriteLine(isPal ? "Палиндром" : "Не палиндром");
    }
}
