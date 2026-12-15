import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Task02 {
    public static void main(String[] args) {
        Set<String> cities = new HashSet<>(Set.of("Москва", "Питер", "Казань", "Сочи"));
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите название города: ");
        String word = sc.nextLine().trim();
        System.out.println(cities.contains(word) ? "Город есть в множестве." : "Города нет в множестве.");
    }
}
