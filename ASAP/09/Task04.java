import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Task04 {
    public static void main(String[] args) {
        String[] raw = {"10", "abc", "20", "xyz", "30"};
        List<Integer> parsed = new ArrayList<>();
        for (String item : raw) {
            try {
                parsed.add(Integer.parseInt(item));
            } catch (NumberFormatException e) {
                System.out.println("Пропущена некорректная строка: "" + item + """);
            }
        }
        int[] result = new int[parsed.size()];
        for (int i = 0; i < parsed.size(); i++) result[i] = parsed.get(i);
        System.out.println("Итоговый массив int[]: " + Arrays.toString(result));
    }
}
