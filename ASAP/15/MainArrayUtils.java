import java.util.Scanner;

public class MainArrayUtils {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите размер массива: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Введите " + n + " элементов:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        System.out.print("Массив: ");
        ArrayUtils.print(arr);
        System.out.println("Сумма: " + ArrayUtils.sum(arr));
        System.out.println("Среднее: " + ArrayUtils.average(arr));
        if (n > 0) {
            System.out.println("Максимум: " + ArrayUtils.max(arr));
            System.out.println("Минимум: " + ArrayUtils.min(arr));
        }
        System.out.print("Обратный: ");
        ArrayUtils.print(ArrayUtils.reverse(arr));
        System.out.println("Содержит 5: " + ArrayUtils.contains(arr, 5));
        System.out.println("Количество чётных: " + ArrayUtils.countEven(arr));
        System.out.print("Копия: ");
        ArrayUtils.print(ArrayUtils.copy(arr));
        System.out.print("Объединение с {10, 20}: ");
        ArrayUtils.print(ArrayUtils.merge(arr, new int[]{10, 20}));
    }
}
