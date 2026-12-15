import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MapTask02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, String> Book = new HashMap<>();
        System.out.print("Сколько контактов записать? ");
        int n = Integer.parseInt(sc.nextLine().trim());

        for (int i = 0; i < n; i++) {
            System.out.print("Имя " + (i + 1) + ": ");
            String name = sc.nextLine().trim();
            System.out.print("Телефон " + (i + 1) + ": ");
            String phone = sc.nextLine().trim();
            Book.put(name, phone);
        }

        System.out.println("\nВсе контакты:");
        Book.forEach((k, v) -> System.out.println(k + " -> " + v));
        System.out.println("Телефон Ани: " + Book.getOrDefault("Аня", "Не найден"));
        System.out.println("Есть ли Петя: " + Book.containsKey("Петя"));
        System.out.println("Размер книги: " + Book.size());
    }
}
