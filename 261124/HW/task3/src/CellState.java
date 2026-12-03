/** Состояние клетки поля с точки зрения игрока. */
public enum CellState {
    UNKNOWN('.'),
    MISS('#'),
    HIT('!'),
    SUNK('V');

    private final char symbol;

    CellState(char symbol) {
        this.symbol = symbol;
    }

    public char getSymbol() {
        return symbol;
    }
}
