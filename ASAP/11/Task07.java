import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class Task07 {
    public static int[] removeDuplicates(int[] arr) {
        Set<Integer> set = new LinkedHashSet<>();
        for (int n : arr) set.add(n);
        int[] res = new int[set.size()];
        int i = 0;
        for (int n : set) res[i++] = n;
        return res;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 1, 5, 3};
        System.out.println("Исходный: " + Arrays.toString(arr));
        System.out.println("Без повторов: " + Arrays.toString(removeDuplicates(arr)));
    }
}
