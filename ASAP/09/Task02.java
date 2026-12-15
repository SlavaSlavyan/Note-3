import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class Task02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите строку: ");
        try {
            String s = sc.nextLine();
            if (s == null || s.isEmpty()) {
                throw new IllegalArgumentException("Строка не должна быть пустой.");
            }
            Set<Character> seen = new LinkedHashSet<>();
            for (char c : s.toCharArray()) {
                if (!Character.isDigit(c)) {
                    seen.add(c);
                }
            }
            StringBuilder sb = new StringBuilder();
            for (char c : seen) sb.append(c);
            System.out.println("Результат: " + sb);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
