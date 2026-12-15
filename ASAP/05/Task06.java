import java.util.Arrays;
import java.util.Scanner;

public class Task06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Первая строка: ");
        char[] a = sc.nextLine().replaceAll("\s+", "").toLowerCase().toCharArray();
        System.out.print("Вторая строка: ");
        char[] b = sc.nextLine().replaceAll("\s+", "").toLowerCase().toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        System.out.println(Arrays.equals(a, b) ? "Анаграммы" : "Не анаграммы");
    }
}
