import java.util.Scanner;

public class Task06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Введите числа через пробел: ");
            String line = sc.nextLine().trim();
            if (line.isEmpty()) throw new IllegalArgumentException("Введена пустая строка.");
            String[] parts = line.split("\s+");
            int[] arr = new int[parts.length];
            for (int i = 0; i < parts.length; i++) {
                arr[i] = Integer.parseInt(parts[i]);
            }
            System.out.print("Введите индекс (0.." + (arr.length - 1) + "): ");
            int idx = Integer.parseInt(sc.nextLine().trim());
            System.out.println("Элемент по индексу " + idx + ": " + arr[idx]);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: все значения и индекс должны быть целыми числами.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Ошибка: индекс выходит за пределы массива.");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
