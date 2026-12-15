public class Task03 {
    public static int sum(int[] arr) {
        if (arr == null || arr.length == 0) return 0;
        int total = 0;
        for (int n : arr) total += n;
        return total;
    }

    public static void main(String[] args) {
        System.out.println("Сумма {1, 2, 3, 4, 5}: " + sum(new int[]{1, 2, 3, 4, 5}));
        System.out.println("Сумма пустого массива: " + sum(new int[]{}));
    }
}
