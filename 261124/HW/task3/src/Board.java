import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** Игровое поле: расставляет корабли, принимает выстрелы, рисует себя. */
public class Board {
    private static final int[] FLEET = {1, 2, 2}; // один однопалубный и два двухпалубных

    private final int size;
    private final Random random = new Random();
    private final CellState[][] view;
    private final List<Ship> ships = new ArrayList<>();

    public Board(int size) {
        this.size = size;
        this.view = new CellState[size][size];
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                view[r][c] = CellState.UNKNOWN;
            }
        }
        placeFleet();
    }

    public int getSize() {
        return size;
    }

    /** Случайная расстановка: корабли не пересекаются и не касаются друг друга (даже по диагонали). */
    private void placeFleet() {
        while (true) {
            ships.clear();
            boolean success = true;
            for (int length : FLEET) {
                Ship ship = tryPlaceShip(length);
                if (ship == null) {
                    success = false;
                    break;
                }
                ships.add(ship);
            }
            if (success) {
                return;
            }
        }
    }

    private Ship tryPlaceShip(int length) {
        for (int attempt = 0; attempt < 200; attempt++) {
            boolean horizontal = random.nextBoolean();
            int row = random.nextInt(horizontal ? size : size - length + 1);
            int col = random.nextInt(horizontal ? size - length + 1 : size);
            List<Coordinate> cells = new ArrayList<>();
            boolean free = true;
            for (int i = 0; i < length; i++) {
                Coordinate c = horizontal ? new Coordinate(row, col + i) : new Coordinate(row + i, col);
                if (!isAreaFree(c)) {
                    free = false;
                    break;
                }
                cells.add(c);
            }
            if (free) {
                return new Ship(cells);
            }
        }
        return null;
    }

    /** Клетка и все её соседи свободны от кораблей. */
    private boolean isAreaFree(Coordinate c) {
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                Coordinate neighbour = new Coordinate(c.getRow() + dr, c.getCol() + dc);
                for (Ship ship : ships) {
                    if (ship.occupies(neighbour)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public ShotResult shoot(Coordinate c) {
        if (view[c.getRow()][c.getCol()] != CellState.UNKNOWN) {
            return ShotResult.ALREADY_SHOT;
        }
        for (Ship ship : ships) {
            if (ship.occupies(c)) {
                ship.hit(c);
                if (ship.isSunk()) {
                    for (Coordinate cell : ship.getCells()) {
                        view[cell.getRow()][cell.getCol()] = CellState.SUNK;
                    }
                    return ShotResult.SUNK;
                }
                view[c.getRow()][c.getCol()] = CellState.HIT;
                return ShotResult.HIT;
            }
        }
        view[c.getRow()][c.getCol()] = CellState.MISS;
        return ShotResult.MISS;
    }

    public boolean allShipsSunk() {
        for (Ship ship : ships) {
            if (!ship.isSunk()) {
                return false;
            }
        }
        return true;
    }

    /** Возвращает поле в виде текста: сверху цифры от 1, слева буквы от А. */
    public String render() {
        StringBuilder sb = new StringBuilder("   ");
        for (int c = 1; c <= size; c++) {
            sb.append(' ').append(c);
        }
        sb.append('\n');
        for (int r = 0; r < size; r++) {
            sb.append(' ').append(Coordinate.ROW_LETTERS.charAt(r)).append(' ');
            for (int c = 0; c < size; c++) {
                sb.append(' ').append(view[r][c].getSymbol());
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
