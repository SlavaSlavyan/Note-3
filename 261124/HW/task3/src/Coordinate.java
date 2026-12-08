import java.util.Objects;

/** Координата клетки: строка (буква) и столбец (цифра). */
public class Coordinate {
    public static final String ROW_LETTERS = "АБВГД";   // кириллица
    private static final String LATIN_LETTERS = "ABCDE"; // те же строки латиницей по порядку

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

    /**
     * Разбирает ввод вида "2А" или "А2" (регистр и пробелы не важны).
     * Возвращает null, если ввод некорректен.
     */
    public static Coordinate parse(String input, int size) {
        if (input == null) {
            return null;
        }
        String s = input.replace(" ", "").toUpperCase();
        if (s.length() != 2) {
            return null;
        }
        char first = s.charAt(0);
        char second = s.charAt(1);
        char digit;
        char letter;
        if (Character.isDigit(first)) {
            digit = first;
            letter = second;
        } else if (Character.isDigit(second)) {
            digit = second;
            letter = first;
        } else {
            return null;
        }
        int col = digit - '1';
        int row = ROW_LETTERS.indexOf(letter);
        if (row < 0) {
            row = LATIN_LETTERS.indexOf(letter);
        }
        if (row < 0 || row >= size || col < 0 || col >= size) {
            return null;
        }
        return new Coordinate(row, col);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Coordinate)) {
            return false;
        }
        Coordinate other = (Coordinate) o;
        return row == other.row && col == other.col;
    }

    @Override
    public int hashCode() {
        return Objects.hash(row, col);
    }
}
