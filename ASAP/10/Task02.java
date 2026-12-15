public class Task02 {
    public static int max(int a, int b) {
        return Math.max(a, b);
    }

    public static int max(int a, int b, int c) {
        return Math.max(max(a, b), c);
    }

    public static void main(String[] args) {
        System.out.println("max(5, 10) = " + max(5, 10));
        System.out.println("max(5, 10, 3) = " + max(5, 10, 3));
        System.out.println("max(7, 2, 9) = " + max(7, 2, 9));
    }
}
