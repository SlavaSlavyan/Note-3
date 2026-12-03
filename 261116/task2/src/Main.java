import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Scanner;

/**
 * Задача 3. Первый отрицательный элемент в каждом окне размера k (дек).
 *
 * В деке храним ИНДЕКСЫ отрицательных элементов текущего окна по возрастанию.
 * Голова дека — первый отрицательный в окне.
 * Индексы, вышедшие за левую границу окна, удаляются с головы.
 */
public class Main {

    static List<Integer> firstNegativeInWindows(int[] arr, int k) {
        List<Integer> result = new ArrayList<>();
        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = 0; i < arr.length; i++) {
            // добавляем новый элемент, если он отрицательный
            if (arr[i] < 0) {
                deque.addLast(i);
            }
            // убираем индексы, вышедшие из окна [i-k+1 .. i]
            while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }
            // окно сформировано
            if (i >= k - 1) {
                result.add(deque.isEmpty() ? 0 : arr[deque.peekFirst()]);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите размер массива: ");
        int n = in.nextInt();
        int[] arr = new int[n];
        System.out.println("Введите " + n + " целых чисел:");
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }
        System.out.print("Введите размер окна k: ");
        int k = in.nextInt();

        if (k <= 0 || k > n) {
            System.out.println("Некорректное k: должно быть от 1 до " + n);
            return;
        }

        System.out.println("Ответ: " + firstNegativeInWindows(arr, k));
    }
}
