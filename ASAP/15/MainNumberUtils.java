import java.util.Scanner;

public class MainNumberUtils {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите целое число n: ");
        int n = sc.nextInt();
        System.out.print("Введите второе число b (для НОД/НОК): ");
        int b = sc.nextInt();

        System.out.println("Простое: " + NumberUtils.isPrime(n));
        System.out.println("НОД(" + n + ", " + b + "): " + NumberUtils.gcd(n, b));
        System.out.println("НОК(" + n + ", " + b + "): " + NumberUtils.lcm(n, b));
        if (n >= 0 && n <= 20) System.out.println("Факториал: " + NumberUtils.factorial(n));
        System.out.println("Сумма цифр: " + NumberUtils.sumDigits(n));
        System.out.println("Количество цифр: " + NumberUtils.countDigits(n));
        System.out.println("Перевёрнутое число: " + NumberUtils.reverseNumber(n));
        System.out.println("Число Армстронга: " + NumberUtils.isArmstrong(n));
        System.out.println("В двоичной системе: " + NumberUtils.toBinary(n));
    }
}
