import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class Task09 {
    public static void main(String[] args) {
        int[] arr = {2, 4, 3, 5, 7, 8, 1, 9, 6};
        int target = 9;
        Set<Integer> seen = new HashSet<>();
        Set<String> pairs = new LinkedHashSet<>();

        for (int n : arr) {
            int comp = target - n;
            if (seen.contains(comp)) {
                int a = Math.min(n, comp);
                int b = Math.max(n, comp);
                pairs.add("(" + a + ", " + b + ")");
            }
            seen.add(n);
        }
        System.out.println("Уникальные пары с суммой " + target + ": " + pairs);
    }
}
