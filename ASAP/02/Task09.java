import java.util.Arrays;

public class Task09 {
    public static void main(String[] args) {
        int[][] matrix = {
            {3, -7, 1},
            {-9, 2, -8},
            {4, -6, 5}
        };
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] < 0) matrix[i][j] = 0;
            }
        }
        System.out.println("Результат:");
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }
}
