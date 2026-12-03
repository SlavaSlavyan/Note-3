import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/** Загаданное число: 4 неповторяющиеся цифры, первая цифра не 0. */
public class SecretNumber {
    public static final int LENGTH = 4;

    private final int[] digits = new int[LENGTH];

    public SecretNumber(Random random) {
        List<Integer> pool = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            pool.add(i);
        }
        do {
            Collections.shuffle(pool, random);
        } while (pool.get(0) == 0);
        for (int i = 0; i < LENGTH; i++) {
            digits[i] = pool.get(i);
        }
    }

    /** Сравнивает догадку (уже проверенную валидатором) с загаданным числом. */
    public GuessResult check(String guess) {
        StringBuilder mask = new StringBuilder();
        List<Character> misplaced = new ArrayList<>();
        int exact = 0;

        for (int i = 0; i < LENGTH; i++) {
            int g = guess.charAt(i) - '0';
            if (g == digits[i]) {
                mask.append(g);
                exact++;
            } else {
                mask.append('*');
                if (contains(g)) {
                    misplaced.add(guess.charAt(i));
                }
            }
        }
        return new GuessResult(mask.toString(), misplaced, exact == LENGTH);
    }

    private boolean contains(int d) {
        for (int x : digits) {
            if (x == d) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int d : digits) {
            sb.append(d);
        }
        return sb.toString();
    }
}
