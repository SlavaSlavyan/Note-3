import java.util.Scanner;

public class Game {
    private Board board;
    private Scanner scanner;
    private char currentPlayer;

    public Game() {
        board = new Board();
        scanner = new Scanner(System.in);
        currentPlayer = 'X';
    }

    public void start() {
        while (true) {
            board.print();
            makeMove();
            if (GameLogic.checkWin(board, currentPlayer)) {
                board.print();
                System.out.println("Победил игрок " + currentPlayer + "!");
                break;
            }
            if (board.isFull()) {
                board.print();
                System.out.println("Ничья!");
                break;
            }
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }
    }

    private void makeMove() {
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
            if (!board.isCellEmpty(row, col)) {
                System.out.println("Ошибка: клетка занята.");
                continue;
            }
            board.setCell(row, col, currentPlayer);
            return;
        }
    }
}