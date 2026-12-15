import java.util.*;

public class BoardModel {
    public static final int SIZE = 12;
    public static final int[] FLEET = {5, 4, 3, 3, 2, 2, 2, 1, 1, 1, 1};

    private final CellState[][] grid = new CellState[SIZE][SIZE];
    private final List<Ship> ships = new ArrayList<>();
    private final Random random = new Random();

    public BoardModel() {
        clear();
    }

    public void clear() {
        for (int r = 0; r < SIZE; r++)
            for (int c = 0; c < SIZE; c++)
                grid[r][c] = CellState.EMPTY;
        ships.clear();
    }

    public boolean canPlace(int r, int c, int len, boolean horizontal) {
        for (int i = 0; i < len; i++) {
            int nr = horizontal ? r : r + i;
            int nc = horizontal ? c + i : c;
            if (nr < 0 || nr >= SIZE || nc < 0 || nc >= SIZE) return false;
            for (int dr = -1; dr <= 1; dr++) {
                for (int dc = -1; dc <= 1; dc++) {
                    int ar = nr + dr, ac = nc + dc;
                    if (ar >= 0 && ar < SIZE && ac >= 0 && ac < SIZE) {
                        if (grid[ar][ac] == CellState.SHIP) return false;
                    }
                }
            }
        }
        return true;
    }

    public boolean placeShip(int r, int c, int len, boolean horizontal) {
        if (!canPlace(r, c, len, horizontal)) return false;
        Ship ship = new Ship();
        for (int i = 0; i < len; i++) {
            int nr = horizontal ? r : r + i;
            int nc = horizontal ? c + i : c;
            grid[nr][nc] = CellState.SHIP;
            ship.addCell(nr, nc);
        }
        ships.add(ship);
        return true;
    }

    public void placeFleetRandomly() {
        clear();
        for (int len : FLEET) {
            boolean placed = false;
            while (!placed) {
                int r = random.nextInt(SIZE);
                int c = random.nextInt(SIZE);
                boolean horiz = random.nextBoolean();
                placed = placeShip(r, c, len, horiz);
            }
        }
    }

    // Возвращает: -1 (уже стреляли), 0 (промах), 1 (попал), 2 (убил)
    public int shoot(int r, int c) {
        CellState st = grid[r][c];
        if (st == CellState.MISS || st == CellState.HIT || st == CellState.SUNK) return -1;
        if (st == CellState.EMPTY) {
            grid[r][c] = CellState.MISS;
            return 0;
        }
        grid[r][c] = CellState.HIT;
        for (Ship s : ships) {
            if (s.occupies(r, c)) {
                s.registerHit();
                if (s.isSunk()) {
                    for (int[] p : s.getCells()) grid[p[0]][p[1]] = CellState.SUNK;
                    return 2;
                }
                return 1;
            }
        }
        return 1;
    }

    public boolean allShipsSunk() {
        if (ships.isEmpty()) return false;
        for (Ship s : ships) if (!s.isSunk()) return false;
        return true;
    }

    public CellState getCell(int r, int c) { return grid[r][c]; }
    public int getPlacedCount() { return ships.size(); }
}
