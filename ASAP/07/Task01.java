import java.util.LinkedHashSet;
import java.util.Set;

public class Task01 {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 3, 7, 1, 9, 5};
        Set<Integer> unique = new LinkedHashSet<>();
        for (int n : arr) unique.add(n);
        System.out.println("Уникальные значения: " + unique);
    }
}
