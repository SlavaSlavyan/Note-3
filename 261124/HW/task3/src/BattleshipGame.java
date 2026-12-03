/** Ход игры «Морской бой». */
public class BattleshipGame {
    private static final int SIZE = 5;

    private final ConsoleReader reader;
    private final Board board = new Board(SIZE);
    private int shots;

    public BattleshipGame(ConsoleReader reader) {
        this.reader = reader;
    }

    public void start() {
        System.out.println("=== Морской бой 5x5 ===");
        System.out.println("Спрятано 3 корабля: один однопалубный и два двухпалубных.");
        System.out.println("Стреляйте по координатам, например: 2А (цифра — столбец, буква — строка).");
        System.out.println("Обозначения: # — мимо, ! — попал, V — корабль уничтожен, . — не проверено.");
        System.out.println();
        System.out.print(board.render());
        try {
            while (!board.allShipsSunk()) {
                Coordinate target = readTarget();
                ShotResult result = board.shoot(target);
                if (result == ShotResult.ALREADY_SHOT) {
                    System.out.println("Вы уже стреляли в эту клетку (выстрел не засчитан).");
                } else {
                    shots++;
                    switch (result) {
                        case MISS:
                            System.out.println("Мимо!");
                            break;
                        case HIT:
                            System.out.println("Попал!");
                            break;
                        default:
                            System.out.println("Попал! Корабль уничтожен!");
                    }
                }
                System.out.println();
                System.out.print(board.render());
            }
            System.out.println("Победа! Все корабли уничтожены. Понадобилось выстрелов: " + shots + ".");
        } catch (InputClosedException e) {
            System.out.println();
            System.out.println("Игра прервана.");
        }
    }

    private Coordinate readTarget() {
        while (true) {
            String line = reader.readLine("Ваш выстрел: ");
            Coordinate c = Coordinate.parse(line, SIZE);
            if (c != null) {
                return c;
            }
            System.out.println("Неверные координаты. Пример: 2А (цифра 1-5 и буква А-Д).");
        }
    }
}
