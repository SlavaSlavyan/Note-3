import java.util.Arrays;

/**
 * Библиотека подпрограмм для работы с целочисленными массивами.
 */
public final class ArrayUtils {
    private ArrayUtils() {}

    public static int sum(int[] arr) {
        if (arr == null) return 0;
        int s = 0;
        for (int n : arr) s += n;
        return s;
    }

    public static double average(int[] arr) {
        if (arr == null || arr.length == 0) return 0.0;
        return (double) sum(arr) / arr.length;
    }

    public static int max(int[] arr) {
        if (arr == null || arr.length == 0) throw new IllegalArgumentException("Массив пуст");
        int m = arr[0];
        for (int n : arr) if (n > m) m = n;
        return m;
    }

    public static int min(int[] arr) {
        if (arr == null || arr.length == 0) throw new IllegalArgumentException("Массив пуст");
        int m = arr[0];
        for (int n : arr) if (n < m) m = n;
        return m;
    }

    public static int[] reverse(int[] arr) {
        int[] res = new int[arr.length];
        for (int i = 0; i < arr.length; i++) res[i] = arr[arr.length - 1 - i];
        return res;
    }

    public static boolean contains(int[] arr, int value) {
        for (int n : arr) if (n == value) return true;
        return false;
    }

    public static int countEven(int[] arr) {
        int c = 0;
        for (int n : arr) if (n % 2 == 0) c++;
        return c;
    }

    public static int[] copy(int[] arr) {
        return Arrays.copyOf(arr, arr.length);
    }

    public static int[] merge(int[] a, int[] b) {
        int[] res = new int[a.length + b.length];
        System.arraycopy(a, 0, res, 0, a.length);
        System.arraycopy(b, 0, res, a.length, b.length);
        return res;
    }

    public static void print(int[] arr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i < arr.length - 1) sb.append("-");
        }
        System.out.println(sb);
    }
}
