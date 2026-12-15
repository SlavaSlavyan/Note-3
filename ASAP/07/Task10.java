import java.util.Collections;
import java.util.Set;

public class Task10 {
    public static void main(String[] args) {
        Set<Integer> set = Set.of(2, 4, 3, 5, 7, 8, 1, 9, 6);
        System.out.println("Минимум: " + Collections.min(set));
        System.out.println("Максимум: " + Collections.max(set));
    }
}
