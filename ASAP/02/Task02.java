public class Task02 {
    public static void main(String[] args) {
        int[] arr = {3, 4, 1, 9, 15};
        int max = arr[0];
        for (int n : arr) {
            if (n > max) max = n;
        }
        System.out.println("Максимум в массиве: " + max);
    }
}
