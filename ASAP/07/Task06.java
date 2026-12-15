import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class Task06 {
    public static void main(String[] args) {
        String text = "java python java c++ python java go";
        String[] words = text.split("\s+");
        Set<String> unique = new LinkedHashSet<>(Arrays.asList(words));
        System.out.println("Уникальные слова: " + unique);
        System.out.println("Количество уникальных слов: " + unique.size());
        System.out.println("Всего слов: " + words.length);
    }
}
