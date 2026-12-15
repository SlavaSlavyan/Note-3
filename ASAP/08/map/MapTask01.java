import java.util.HashMap;
import java.util.Map;

public class MapTask01 {
    public static void main(String[] args) {
        Map<String, String> Book = new HashMap<>();
        Book.put("Аня", "+7-999-111-22-33");
        Book.put("Иван", "+7-999-222-33-44");
        Book.put("Оля", "+7-999-333-44-55");

        System.out.println("Все контакты:");
        for (Map.Entry<String, String> e : Book.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
        System.out.println("Телефон Ани: " + Book.get("Аня"));
        System.out.println("Есть ли Петя: " + Book.containsKey("Петя"));
        System.out.println("Размер книги: " + Book.size());
    }
}
