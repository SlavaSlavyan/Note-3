/** Координата клетки: столбец — буква (A, B, ...), строка — число (1, 2, ...). */
public class Coordinate {
    private final int row;
    private final int col;

    public Coordinate(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    /** Разбирает ввод вида "B3". Возвращает null, если ввод некорректен или вне поля. */
    public static Coordinate parse(String input, int size) {
        if (input == null) {
            return null;
        }
        String s = input.trim().toUpperCase();
        if (s.length() < 2) {
            return null;
        }
        int col = s.charAt(0) - 'A';
        int row;
        try {
            row = Integer.parseInt(s.substring(1)) - 1;
        } catch (NumberFormatException e) {
            return null;
        }
        if (col < 0 || col >= size || row < 0 || row >= size) {
            return null;
        }
        return new Coordinate(row, col);
    }

    @Override
    public String toString() {
        return "" + (char) ('A' + col) + (row + 1);
    }
}
