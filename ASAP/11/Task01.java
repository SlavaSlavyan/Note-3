import java.util.Scanner;

public class Task01 {
    public static boolean isEven(int n) {
        return n % 2 == 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите 5 целых чисел:");
        for (int i = 0; i < 5; i++) {
            int n = sc.nextInt();
            System.out.println(n + " -> " + (isEven(n) ? "чётное" : "нечётное"));
        }
    }
}
