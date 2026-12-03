import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

/** Хранит историю результатов в текстовом файле: одна строка = одна игра (имя победителя). */
public class ScoreStorage {
    private final Path file;

    public ScoreStorage(String fileName) {
        this.file = Paths.get(fileName);
    }

    /** Читает историю; если файла нет или он пуст — возвращает пустой список. */
    public List<String> load() {
        List<String> winners = new ArrayList<>();
        if (!Files.exists(file)) {
            return winners;
        }
        try {
            for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
                if (!line.trim().isEmpty()) {
                    winners.add(line.trim());
                }
            }
        } catch (IOException e) {
            System.out.println("Не удалось прочитать файл счёта: " + e.getMessage());
        }
        return winners;
    }

    public void save(String winnerName) {
        try (BufferedWriter w = Files.newBufferedWriter(file, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            w.write(winnerName);
            w.newLine();
        } catch (IOException e) {
            System.out.println("Не удалось записать счёт: " + e.getMessage());
        }
    }

    /** Печатает счёт всех игр. */
    public void printScore(String playerName, String computerName) {
        List<String> history = load();
        if (history.isEmpty()) {
            System.out.println("Счет пуст.");
            return;
        }
        int p = 0;
        int c = 0;
        System.out.println("История игр:");
        for (int i = 0; i < history.size(); i++) {
            String w = history.get(i);
            System.out.println("  Игра " + (i + 1) + ": победил " + w);
            if (w.equals(playerName)) {
                p++;
            } else if (w.equals(computerName)) {
                c++;
            }
        }
        System.out.println("Общий счёт: " + playerName + " " + p + " : " + c + " " + computerName);
    }
}
