import java.util.Scanner;

public class TicTacToeProcedural {

    static char[][] board = new char[3][3];
    static Scanner scanner = new Scanner(System.in);
    static char currentPlayer = 'X';

    public static void main(String[] args) {
        initBoard();
        while (true) {
            printBoard();
            makeMove();
            if (checkWin()) {
                printBoard();
                System.out.println("Победил игрок " + currentPlayer + "!");
                break;
            }
            if (isDraw()) {
                printBoard();
                System.out.println("Ничья!");
                break;
            }
            switchPlayer();
        }
    }

    static void initBoard() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = ' ';
    }

    static void printBoard() {
        System.out.println("  1 2 3");
        for (int i = 0; i < 3; i++) {
            System.out.print((i + 1) + " ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j]);
                if (j < 2) System.out.print("|");
            }
            System.out.println();
            if (i < 2) System.out.println("  -----");
        }
    }

    static void makeMove() {
        while (true) {
            System.out.print("Игрок " + currentPlayer + ", введите ход (строка и столбец 1-3): ");
            String line = scanner.nextLine().trim();
            String[] parts = line.split("\\s+");
            if (parts.length != 2) {
                System.out.println("Ошибка: введите два числа от 1 до 3.");
                continue;
            }
            int row, col;
            try {
                row = Integer.parseInt(parts[0]) - 1;
                col = Integer.parseInt(parts[1]) - 1;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите числа.");
                continue;
            }
            if (row < 0 || row > 2 || col < 0 || col > 2) {
                System.out.println("Ошибка: координаты вне диапазона 1-3.");
                continue;
            }
            if (board[row][col] != ' ') {
                System.out.println("Ошибка: клетка занята.");
                continue;
            }
            board[row][col] = currentPlayer;
            return;
        }
    }

    static boolean checkWin() {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != ' ' && board[i][0] == board[i][1] && board[i][1] == board[i][2]) return true;
            if (board[0][i] != ' ' && board[0][i] == board[1][i] && board[1][i] == board[2][i]) return true;
        }
        if (board[0][0] != ' ' && board[0][0] == board[1][1] && board[1][1] == board[2][2]) return true;
        if (board[0][2] != ' ' && board[0][2] == board[1][1] && board[1][1] == board[2][0]) return true;
        return false;
    }

    static boolean isDraw() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == ' ') return false;
        return true;
    }

    static void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }
}