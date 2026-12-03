import java.util.NoSuchElementException;
import java.util.Scanner;

/** Обёртка над Scanner: не падает, а сообщает о конце ввода. */
public class ConsoleInput {
    private final Scanner scanner = new Scanner(System.in);

    /** Читает строку; при конце ввода бросает InputEndedException. */
    public String readLine(String prompt) {
        System.out.print(prompt);
        try {
            return scanner.nextLine();
        } catch (NoSuchElementException | IllegalStateException e) {
            throw new InputEndedException();
        }
    }

    public boolean askYesNo(String prompt) {
        while (true) {
            String a = readLine(prompt).trim().toLowerCase();
            if (a.equals("да") || a.equals("д") || a.equals("y") || a.equals("yes")) {
                return true;
            }
            if (a.equals("нет") || a.equals("н") || a.equals("n") || a.equals("no")) {
                return false;
            }
            System.out.println("Введите «да» или «нет».");
        }
    }

    public static class InputEndedException extends RuntimeException {
    }
}
