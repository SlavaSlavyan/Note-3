import java.util.Scanner;

public class Task04 {
    public static int sumDigits(int n) {
        n = Math.abs(n);
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    public static int countDigits(int n) {
        n = Math.abs(n);
        if (n == 0) return 1;
        int count = 0;
        while (n > 0) {
            count++;
            n /= 10;
        }
        return count;
    }

    public static double averageDigits(int n) {
        return (double) sumDigits(n) / countDigits(n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите целое число: ");
        int n = sc.nextInt();
        System.out.println("Сумма цифр: " + sumDigits(n));
        System.out.println("Количество цифр: " + countDigits(n));
        System.out.println("Среднее арифметическое цифр: " + averageDigits(n));
    }
}
