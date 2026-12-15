import java.util.LinkedHashMap;
import java.util.Map;

public class MapTask05 {
    public static void main(String[] args) {
        Map<String, String> ruToEn = new LinkedHashMap<>();
        ruToEn.put("кот", "cat");
        ruToEn.put("пёс", "dog");
        ruToEn.put("дом", "house");

        Map<String, String> enToRu = new LinkedHashMap<>();
        for (Map.Entry<String, String> e : ruToEn.entrySet()) {
            enToRu.put(e.getValue(), e.getKey());
        }

        System.out.println("Исходный словарь: " + ruToEn);
        System.out.println("Обратный словарь: " + enToRu);
    }
}
