import java.util.ArrayList;
import java.util.List;

public class Ship {
    private final List<int[]> cells = new ArrayList<>();
    private int hits = 0;

    public void addCell(int r, int c) {
        cells.add(new int[]{r, c});
    }

    public boolean occupies(int r, int c) {
        for (int[] p : cells) {
            if (p[0] == r && p[1] == c) return true;
        }
        return false;
    }

    public void registerHit() { hits++; }
    public boolean isSunk() { return hits >= cells.size(); }
    public List<int[]> getCells() { return cells; }
}
