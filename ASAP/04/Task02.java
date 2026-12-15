import java.util.Scanner;

public class Task02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите строку: ");
        String s = sc.nextLine();
        System.out.println("Длина строки: " + s.length());
        if (!s.isEmpty()) {
            System.out.println("Первый символ: " + s.charAt(0));
            System.out.println("Последний символ: " + s.charAt(s.length() - 1));
        } else {
            System.out.println("Строка пустая.");
        }
    }
}
