/** Игрок-человек: вводит координаты с клавиатуры. */
public class HumanPlayer extends Player {
    private final ConsoleInput input;

    public HumanPlayer(String name, ConsoleInput input) {
        super(name);
        this.input = input;
    }

    @Override
    public void placeShips() {
        System.out.println("Расставьте " + Board.SHIPS_COUNT + " корабля (например, B3).");
        System.out.println("Корабли не могут стоять рядом (в том числе по диагонали).");
        int placed = 0;
        while (placed < Board.SHIPS_COUNT) {
            System.out.println(board.render(true));
            String line = input.readLine("Корабль " + (placed + 1) + ", координаты: ");
            Coordinate c = Coordinate.parse(line, Board.SIZE);
            if (c == null) {
                System.out.println("Некорректные координаты. Формат: буква A-"
                        + (char) ('A' + Board.SIZE - 1) + " и число 1-" + Board.SIZE + ".");
            } else if (!board.placeShip(c)) {
                System.out.println("Нельзя: рядом уже есть корабль (нужна свободная клетка вокруг).");
            } else {
                placed++;
            }
        }
        System.out.println(board.render(true));
    }

    @Override
    public Coordinate chooseShot(Board enemyBoard) {
        while (true) {
            String line = input.readLine("Ваш выстрел: ");
            Coordinate c = Coordinate.parse(line, Board.SIZE);
            if (c == null) {
                System.out.println("Некорректные координаты.");
            } else if (enemyBoard.alreadyShot(c)) {
                System.out.println("Вы уже стреляли в эту клетку.");
            } else {
                return c;
            }
        }
    }
}
