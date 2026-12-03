import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Корабль из одной или нескольких палуб. */
public class Ship {
    private final List<Coordinate> cells;
    private final Set<Coordinate> hits = new HashSet<>();

    public Ship(List<Coordinate> cells) {
        this.cells = cells;
    }

    public List<Coordinate> getCells() {
        return cells;
    }

    public boolean occupies(Coordinate c) {
        return cells.contains(c);
    }

    public void hit(Coordinate c) {
        if (occupies(c)) {
            hits.add(c);
        }
    }

    public boolean isSunk() {
        return hits.size() == cells.size();
    }
}
