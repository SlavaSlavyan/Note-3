import java.util.Scanner;

public class HumanPlayer extends Player {
    private final Scanner scanner;

    public HumanPlayer(String name, Symbol symbol, Scanner scanner) {
        super(name, symbol);
        this.scanner = scanner;
    }

    @Override
    public Move chooseMove(Board board) {
        while (true) {
            System.out.print("Игрок " + name + " (" + symbol + "), введите ход (строка и столбец 1-3): ");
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
            Cell cell = board.getCell(row, col);
            if (!cell.isEmpty()) {
                System.out.println("Ошибка: клетка занята.");
                continue;
            }
            return new Move(cell);
        }
    }
}