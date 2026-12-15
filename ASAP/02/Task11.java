import java.util.Arrays;

public class Task11 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int evenCount = 0;
        for (int n : arr) {
            if (n % 2 == 0) evenCount++;
        }
        int[] evens = new int[evenCount];
        int[] odds = new int[arr.length - evenCount];
        int ei = 0, oi = 0;
        for (int n : arr) {
            if (n % 2 == 0) evens[ei++] = n;
            else odds[oi++] = n;
        }
        System.out.println("Чётные: " + Arrays.toString(evens));
        System.out.println("Нечётные: " + Arrays.toString(odds));
    }
}
