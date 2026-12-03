import java.util.NoSuchElementException;
import java.util.Random;
import java.util.Scanner;

/** Логика игры «Угадай число 2.0». */
public class Game {
    private final Scanner scanner;
    private final GuessValidator validator = new GuessValidator();
    private final Random random = new Random();

    public Game(Scanner scanner) {
        this.scanner = scanner;
    }

    public void run() {
        System.out.println("Я загадал 4-значное число с неповторяющимися цифрами. Попробуй угадать!");
        System.out.println("(для выхода введите 'выход')");
        do {
            playRound();
        } while (askAgain());
        System.out.println("Спасибо за игру!");
    }

    private void playRound() {
        SecretNumber secret = new SecretNumber(random);
        int attempts = 0;
        while (true) {
            String input = readLine("Ваша догадка: ");
            if (input == null || input.trim().equalsIgnoreCase("выход")) {
                System.out.println("Загаданное число было: " + secret);
                return;
            }
            String error = validator.validate(input);
            if (error != null) {
                System.out.println("Ошибка: " + error);
                continue;
            }
            attempts++;
            GuessResult result = secret.check(input.trim());
            System.out.println(result);
            if (result.isWin()) {
                System.out.println("Поздравляю! Вы угадали число " + secret + ". Попыток: " + attempts);
                return;
            }
        }
    }

    private boolean askAgain() {
        while (true) {
            String answer = readLine("Сыграть ещё раз? (да/нет): ");
            if (answer == null) {
                return false;
            }
            answer = answer.trim().toLowerCase();
            if (answer.equals("да") || answer.equals("д") || answer.equals("yes") || answer.equals("y")) {
                return true;
            }
            if (answer.equals("нет") || answer.equals("н") || answer.equals("no") || answer.equals("n")) {
                return false;
            }
            System.out.println("Введите «да» или «нет».");
        }
    }

    /** Возвращает null, если ввод закончился (Ctrl+D / конец потока). */
    private String readLine(String prompt) {
        System.out.print(prompt);
        try {
            return scanner.nextLine();
        } catch (NoSuchElementException | IllegalStateException e) {
            System.out.println();
            return null;
        }
    }
}
