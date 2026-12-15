import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class Task07 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 5, 1, 6, 5};
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new LinkedHashSet<>();
        for (int n : arr) {
            if (!seen.add(n)) {
                duplicates.add(n);
            }
        }
        System.out.println("Числа, встречающиеся > 1 раза: " + duplicates);
    }
}
