using System;

class Task07
{
    static void Main()
    {
        int[,] m = { { 3, -7, 1 }, { -9, 2, -8 }, { 4, -6, 5 } };
        for (int i = 0; i < m.GetLength(0); i++)
        {
            for (int j = 0; j < m.GetLength(1); j++)
            {
                if (m[i, j] < 0) m[i, j] = 0;
                Console.Write(m[i, j] + " ");
            }
            Console.WriteLine();
        }
    }
}
