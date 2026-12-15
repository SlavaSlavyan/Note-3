import java.util.Scanner;

public class Task06 {
    public static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        int[] preset = {1, 2, 3, 4, 17, 25, 29, 100};
        for (int n : preset) {
            System.out.println(n + " -> " + isPrime(n));
        }
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите 3 числа для проверки:");
        for (int i = 0; i < 3; i++) {
            int n = sc.nextInt();
            System.out.println(n + " -> " + isPrime(n));
        }
    }
}
