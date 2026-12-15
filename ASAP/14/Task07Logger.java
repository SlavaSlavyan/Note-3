import java.io.*;
import java.util.*;

public class Task07Logger {
    private static final String LOG_FILE = "app.log";
    private static final Set<String> LEVELS = Set.of("INFO", "WARNING", "ERROR");

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(LOG_FILE, true))) {
            while (true) {
                System.out.print("Введите лог (уровень:текст) или 'выход': ");
                String line = sc.nextLine().trim();
                if (line.equalsIgnoreCase("выход")) break;
                int colon = line.indexOf(':');
                if (colon == -1) {
                    System.out.println("Неверный формат! Используйте уровень:текст");
                    continue;
                }
                String level = line.substring(0, colon).trim().toUpperCase();
                String msg = line.substring(colon + 1).trim();
                if (!LEVELS.contains(level)) {
                    System.out.println("Недопустимый уровень! Разрешены: INFO, WARNING, ERROR");
                    continue;
                }
                if (msg.isEmpty()) {
                    System.out.println("Пустое сообщение пропущено.");
                    continue;
                }
                writer.write("[" + level + "] " + msg);
                writer.newLine();
                writer.flush();
            }
        } catch (IOException e) {
            System.out.println("Ошибка записи: " + e.getMessage());
        }

        int total = 0, info = 0, warn = 0, err = 0;
        List<String> errors = new ArrayList<>();
        String longestMsg = "";
        try (BufferedReader reader = new BufferedReader(new FileReader(LOG_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                total++;
                if (line.startsWith("[INFO]")) info++;
                else if (line.startsWith("[WARNING]")) warn++;
                else if (line.startsWith("[ERROR]")) { err++; errors.add(line); }
                int idx = line.indexOf("] ");
                String msg = idx != -1 ? line.substring(idx + 2) : line;
                if (msg.length() > longestMsg.length()) longestMsg = msg;
            }
            System.out.println("\n=== Статистика по " + LOG_FILE + " ===");
            System.out.println("Всего строк: " + total);
            System.out.println("INFO: " + info);
            System.out.println("WARNING: " + warn);
            System.out.println("ERROR: " + err);
            System.out.println("\nОшибки:");
            for (String eLine : errors) System.out.println("  " + eLine);
            System.out.println("\nСамое длинное сообщение: " + longestMsg);
        } catch (IOException e) {
            System.out.println("Ошибка чтения: " + e.getMessage());
        }
    }
}
