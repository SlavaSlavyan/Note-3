import java.util.*;

public class HangmanModel {
    private static final String[] WORDS = {
        "программа", "алгоритм", "компьютер", "библиотека", "переменная",
        "массив", "интерфейс", "клавиатура", "монитор", "объект"
    };
    private static final int MAX_ERRORS = 6;
    private final Random random = new Random();

    private String secretWord;
    private final Set<Character> guessedLetters = new HashSet<>();
    private final List<Character> wrongLetters = new ArrayList<>();

    public HangmanModel() {
        reset();
    }

    public void reset() {
        secretWord = WORDS[random.nextInt(WORDS.length)];
        guessedLetters.clear();
        wrongLetters.clear();
    }

    public void guess(char ch) throws InvalidGuessException {
        if (isWon() || isLost()) {
            throw new InvalidGuessException("Игра уже завершена! Начните новую игру.");
        }
        char letter = Character.toLowerCase(ch);
        if (!((letter >= 'а' && letter <= 'я') || letter == 'ё')) {
            throw new InvalidGuessException("Введите одну русскую букву!");
        }
        if (guessedLetters.contains(letter) || wrongLetters.contains(letter)) {
            throw new InvalidGuessException("Буква «" + letter + "» уже была введена!");
        }
        if (secretWord.indexOf(letter) >= 0) {
            guessedLetters.add(letter);
        } else {
            wrongLetters.add(letter);
        }
    }

    public String getMaskedWord() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < secretWord.length(); i++) {
            char c = secretWord.charAt(i);
            sb.append(guessedLetters.contains(c) ? Character.toUpperCase(c) : '_');
            if (i < secretWord.length() - 1) sb.append(' ');
        }
        return sb.toString();
    }

    public int getErrors() { return wrongLetters.size(); }
    public int getMaxErrors() { return MAX_ERRORS; }
    public List<Character> getWrongLetters() { return Collections.unmodifiableList(wrongLetters); }
    public String getSecretWord() { return secretWord; }

    public boolean isWon() {
        for (char c : secretWord.toCharArray()) {
            if (!guessedLetters.contains(c)) return false;
        }
        return true;
    }

    public boolean isLost() {
        return wrongLetters.size() >= MAX_ERRORS;
    }
}
