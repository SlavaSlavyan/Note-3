/** Игрок (человек или компьютер) со своим полем. */
public abstract class Player {
    private final String name;
    protected final Board board = new Board();

    protected Player(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Board getBoard() {
        return board;
    }

    /** Расставляет все корабли на своём поле. */
    public abstract void placeShips();

    /** Выбирает клетку для выстрела по полю противника (клетка ещё не обстреливалась). */
    public abstract Coordinate chooseShot(Board enemyBoard);
}
