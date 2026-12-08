import java.util.Scanner;

/** Безопасное чтение данных с консоли. */
public class ConsoleReader {
    private final Scanner scanner = new Scanner(System.in, "UTF-8");

    public String readLine(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            throw new InputClosedException();
        }
        return scanner.nextLine().trim();
    }

    /** Читает целое число в диапазоне [min, max], пока пользователь не введёт корректное значение. */
    public int readInt(String prompt, int min, int max) {
        while (true) {
            String line = readLine(prompt);
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Число должно быть от " + min + " до " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Это не число. Попробуйте ещё раз.");
            }
        }
    }
}
