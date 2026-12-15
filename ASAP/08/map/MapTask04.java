import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class MapTask04 {
    private static String formatStock(Map<String, Integer> stock) {
        if (stock.isEmpty()) return "пусто";
        List<String> parts = new ArrayList<>();
        for (Map.Entry<String, Integer> e : stock.entrySet()) {
            parts.add(e.getKey() + " - " + e.getValue() + " шт.");
        }
        return String.join(", ", parts);
    }

    public static void main(String[] args) {
        Map<String, Integer> stock = new LinkedHashMap<>();
        stock.put("Яблоки", 10);
        stock.put("Бананы", 3);
        stock.put("Груши", 7);
        stock.put("Сливы", 2);

        int day = 1;
        while (!stock.isEmpty()) {
            System.out.println(day + " день");
            System.out.println("Товары на складе: " + formatStock(stock));

            boolean removed = stock.entrySet().removeIf(e -> e.getValue() < 5);
            if (removed) {
                System.out.println("Списываем товары, остается: " + formatStock(stock));
            } else {
                System.out.println("Нет товаров меньше 5 для списывания");
            }
            System.out.println();

            for (String key : new ArrayList<>(stock.keySet())) {
                stock.put(key, stock.get(key) - 1);
            }
            day++;
        }
    }
}
