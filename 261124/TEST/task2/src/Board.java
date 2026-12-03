/** Игровое поле: однопалубные корабли и выстрелы по нему. */
public class Board {
    public static final int SIZE = 5;
    public static final int SHIPS_COUNT = 3;

    private final boolean[][] ships = new boolean[SIZE][SIZE];
    private final boolean[][] shots = new boolean[SIZE][SIZE];
    private int shipsLeft = 0;

    /** Можно ли поставить корабль: вокруг клетки (включая диагонали и саму клетку) нет кораблей. */
    public boolean canPlace(Coordinate c) {
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                int r = c.getRow() + dr;
                int col = c.getCol() + dc;
                if (inBounds(r, col) && ships[r][col]) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean placeShip(Coordinate c) {
        if (!canPlace(c)) {
            return false;
        }
        ships[c.getRow()][c.getCol()] = true;
        shipsLeft++;
        return true;
    }

    public boolean alreadyShot(Coordinate c) {
        return shots[c.getRow()][c.getCol()];
    }

    public ShotResult shoot(Coordinate c) {
        shots[c.getRow()][c.getCol()] = true;
        if (ships[c.getRow()][c.getCol()]) {
            shipsLeft--;
            return ShotResult.HIT;
        }
        return ShotResult.MISS;
    }

    public int getShipsLeft() {
        return shipsLeft;
    }

    public boolean allSunk() {
        return shipsLeft == 0;
    }

    /**
     * Рисует поле. showShips = true — показывать корабли (S);
     * X — попадание, o — промах, . — неизвестно/пусто.
     */
    public String render(boolean showShips) {
        StringBuilder sb = new StringBuilder("   ");
        for (int c = 0; c < SIZE; c++) {
            sb.append((char) ('A' + c)).append(' ');
        }
        sb.append('\n');
        for (int r = 0; r < SIZE; r++) {
            sb.append(String.format("%2d ", r + 1));
            for (int c = 0; c < SIZE; c++) {
                char ch = '.';
                if (shots[r][c]) {
                    ch = ships[r][c] ? 'X' : 'o';
                } else if (showShips && ships[r][c]) {
                    ch = 'S';
                }
                sb.append(ch).append(' ');
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    private boolean inBounds(int r, int c) {
        return r >= 0 && r < SIZE && c >= 0 && c < SIZE;
    }
}
