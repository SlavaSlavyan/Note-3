import java.util.Scanner;

public class Task03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите строку: ");
        String s = sc.nextLine().trim();
        int count = s.isEmpty() ? 0 : s.split("\s+").length;
        System.out.println("Количество слов: " + count);
    }
}
