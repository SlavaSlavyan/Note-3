import java.util.HashSet;
import java.util.Set;

public class Task04 {
    public static void main(String[] args) {
        Set<String> user1 = new HashSet<>(Set.of("Аня", "Иван", "Оля", "Петя"));
        Set<String> user2 = new HashSet<>(Set.of("Иван", "Оля", "Маша", "Дима"));
        Set<String> common = new HashSet<>(user1);
        common.retainAll(user2);
        System.out.println("Общие друзья: " + common);
    }
}
