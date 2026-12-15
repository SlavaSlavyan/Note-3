import java.util.Random;
import java.util.Scanner;

public class Task08 {
    static char[][] initBoard() {
        char[][] b = new char[3][3];
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                b[i][j] = '.';
        return b;
    }

    static void printBoard(char[][] b) {
        System.out.println("  1 2 3");
        for (int i = 0; i < 3; i++) {
            System.out.print((i + 1) + " ");
            for (int j = 0; j < 3; j++) {
                System.out.print(b[i][j] + " ");
            }
            System.out.println();
        }
    }

    static boolean checkWin(char[][] b, char p) {
        for (int i = 0; i < 3; i++) {
            if (b[i][0] == p && b[i][1] == p && b[i][2] == p) return true;
            if (b[0][i] == p && b[1][i] == p && b[2][i] == p) return true;
        }
        return (b[0][0] == p && b[1][1] == p && b[2][2] == p) ||
               (b[0][2] == p && b[1][1] == p && b[2][0] == p);
    }

    static boolean isBoardFull(char[][] b) {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (b[i][j] == '.') return false;
        return true;
    }

    static void makePlayerMove(char[][] b, char p, Scanner sc) {
        while (true) {
            System.out.print("Игрок " + p + ", введите строку и столбец (1-3): ");
            int r = sc.nextInt() - 1;
            int c = sc.nextInt() - 1;
            if (r >= 0 && r < 3 && c >= 0 && c < 3 && b[r][c] == '.') {
                b[r][c] = p;
                break;
            }
            System.out.println("Некорректный ход, попробуйте снова.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] board = initBoard();
        char current = new Random().nextBoolean() ? 'X' : 'O';
        System.out.println("Первым ходит: " + current);

        while (true) {
            printBoard(board);
            makePlayerMove(board, current, sc);
            if (checkWin(board, current)) {
                printBoard(board);
                System.out.println("Победил игрок " + current + "!");
                break;
            }
            if (isBoardFull(board)) {
                printBoard(board);
                System.out.println("Ничья!");
                break;
            }
            current = (current == 'X') ? 'O' : 'X';
        }
    }
}
