import java.util.HashSet;
import java.util.Set;

public class Task05 {
    public static void main(String[] args) {
        Set<Integer> a = new HashSet<>(Set.of(1, 2, 4, 5));
        Set<Integer> b = new HashSet<>(Set.of(3, 4, 5, 7));

        Set<Integer> union = new HashSet<>(a);
        union.addAll(b);

        Set<Integer> intersection = new HashSet<>(a);
        intersection.retainAll(b);

        Set<Integer> diffAB = new HashSet<>(a);
        diffAB.removeAll(b);

        Set<Integer> diffBA = new HashSet<>(b);
        diffBA.removeAll(a);

        System.out.println("Объединение: " + union);
        System.out.println("Общие элементы: " + intersection);
        System.out.println("В A, но нет в B: " + diffAB);
        System.out.println("В B, но нет в A: " + diffBA);
        System.out.println("Число 3 есть в A: " + a.contains(3) + ", в B: " + b.contains(3));
    }
}
