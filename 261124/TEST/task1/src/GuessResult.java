import java.util.List;

/** Результат одной попытки. */
public class GuessResult {
    private final String mask;
    private final List<Character> misplaced;
    private final boolean win;

    public GuessResult(String mask, List<Character> misplaced, boolean win) {
        this.mask = mask;
        this.misplaced = misplaced;
        this.win = win;
    }

    public boolean isWin() {
        return win;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Угадал: " + mask + "\n");
        sb.append("Числа есть, но не на своем месте: ");
        if (misplaced.isEmpty()) {
            sb.append("нет");
        } else {
            for (int i = 0; i < misplaced.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(misplaced.get(i));
            }
            sb.append('.');
        }
        return sb.toString();
    }
}
