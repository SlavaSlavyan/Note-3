public class Task03 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int count = 0, sum = 0;
        for (int n : arr) {
            if (n % 2 == 0) {
                count++;
                sum += n;
            }
        }
        System.out.println("Чётных чисел: " + count + ", их сумма: " + sum);
    }
}
