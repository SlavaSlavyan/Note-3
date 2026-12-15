/**
 * Библиотека подпрограмм для работы с числами.
 */
public final class NumberUtils {
    private NumberUtils() {}

    public static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }

    public static int lcm(int a, int b) {
        if (a == 0 || b == 0) return 0;
        return Math.abs(a / gcd(a, b) * b);
    }

    public static long factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("n должно быть >= 0");
        long res = 1;
        for (int i = 2; i <= n; i++) res *= i;
        return res;
    }

    public static int sumDigits(int n) {
        n = Math.abs(n);
        int sum = 0;
        while (n > 0) { sum += n % 10; n /= 10; }
        return sum;
    }

    public static int countDigits(int n) {
        n = Math.abs(n);
        if (n == 0) return 1;
        int c = 0;
        while (n > 0) { c++; n /= 10; }
        return c;
    }

    public static int reverseNumber(int n) {
        int sign = n < 0 ? -1 : 1;
        n = Math.abs(n);
        int rev = 0;
        while (n > 0) {
            rev = rev * 10 + n % 10;
            n /= 10;
        }
        return rev * sign;
    }

    public static boolean isArmstrong(int n) {
        if (n < 0) return false;
        int digits = countDigits(n);
        int temp = n, sum = 0;
        while (temp > 0) {
            sum += (int) Math.pow(temp % 10, digits);
            temp /= 10;
        }
        return sum == n;
    }

    public static String toBinary(int n) {
        return Integer.toBinaryString(n);
    }
}
