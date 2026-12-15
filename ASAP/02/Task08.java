public class Task08 {
    public static void main(String[] args) {
        int[][] matrix = {
            {3, 7, 1},
            {9, 2, 8},
            {4, 6, 5}
        };
        int max = matrix[0][0];
        for (int[] row : matrix) {
            for (int val : row) {
                if (val > max) max = val;
            }
        }
        System.out.println("Максимальный элемент: " + max);
    }
}
