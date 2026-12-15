import java.util.LinkedHashMap;
import java.util.Map;

public class MapTask03 {
    public static void main(String[] args) {
        Map<String, Integer> products = new LinkedHashMap<>();
        products.put("Хлеб", 40);
        products.put("Молоко", 80);
        products.put("Сыр", 350);
        products.put("Масло", 200);

        String minName = null, maxName = null;
        int minPrice = Integer.MAX_VALUE, maxPrice = Integer.MIN_VALUE;
        int sum = 0;

        for (Map.Entry<String, Integer> e : products.entrySet()) {
            System.out.println(e.getKey() + " - " + e.getValue() + " руб.");
            int price = e.getValue();
            sum += price;
            if (price < minPrice) { minPrice = price; minName = e.getKey(); }
            if (price > maxPrice) { maxPrice = price; maxName = e.getKey(); }
        }

        System.out.println("Самый дешёвый: " + minName + " (" + minPrice + " руб.)");
        System.out.println("Самый дорогой: " + maxName + " (" + maxPrice + " руб.)");
        System.out.printf("Средняя цена: %.2f руб.%n", (double) sum / products.size());
    }
}
