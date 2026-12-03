import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/** Компьютер: ставит корабли и стреляет случайно (без повторов). */
public class ComputerPlayer extends Player {
    private final Random random = new Random();

    public ComputerPlayer(String name) {
        super(name);
    }

    @Override
    public void placeShips() {
        List<Coordinate> cells = allCells();
        Collections.shuffle(cells, random);
        int placed = 0;
        for (Coordinate c : cells) {
            if (placed == Board.SHIPS_COUNT) {
                break;
            }
            if (board.placeShip(c)) {
                placed++;
            }
        }
    }

    @Override
    public Coordinate chooseShot(Board enemyBoard) {
        List<Coordinate> free = new ArrayList<>();
        for (Coordinate c : allCells()) {
            if (!enemyBoard.alreadyShot(c)) {
                free.add(c);
            }
        }
        return free.get(random.nextInt(free.size()));
    }

    private List<Coordinate> allCells() {
        List<Coordinate> cells = new ArrayList<>();
        for (int r = 0; r < Board.SIZE; r++) {
            for (int c = 0; c < Board.SIZE; c++) {
                cells.add(new Coordinate(r, c));
            }
        }
        return cells;
    }
}
