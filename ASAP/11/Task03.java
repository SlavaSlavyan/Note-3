public class Task03 {
    public static long factorial(int n) {
        if (n < 0) return -1;
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        int[] tests = {0, 1, 5, 10, -5};
        for (int n : tests) {
            System.out.println(n + "! = " + factorial(n));
        }
    }
}
