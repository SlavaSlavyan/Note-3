using System;

class Task02
{
    static void Main()
    {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        for (int i = arr.Length - 1; i >= 0; i--)
        {
            Console.Write(arr[i] + (i > 0 ? " " : "\n"));
        }
    }
}
