public class Task04 {
    public static String reverse(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    public static void main(String[] args) {
        System.out.println(reverse("Java"));
        System.out.println(reverse("Привет, мир!"));
    }
}
