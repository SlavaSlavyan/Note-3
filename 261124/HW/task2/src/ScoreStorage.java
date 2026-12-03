import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Хранит результаты партий в текстовом файле. */
public class ScoreStorage {
    private final Path file;

    public ScoreStorage(String fileName) {
        this.file = Paths.get(fileName);
    }

    /** Дописывает результат партии в конец файла. */
    public boolean save(GameRecord record) {
        try {
            Files.write(file, Collections.singletonList(record.toLine()), StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            return true;
        } catch (IOException e) {
            System.out.println("Не удалось записать счёт в файл: " + e.getMessage());
            return false;
        }
    }

    /** Читает все партии. Если файла нет или он пуст — вернёт пустой список. */
    public List<GameRecord> loadAll() {
        List<GameRecord> records = new ArrayList<>();
        if (!Files.exists(file)) {
            return records;
        }
        try {
            for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                GameRecord record = GameRecord.fromLine(line);
                if (record != null) {
                    records.add(record);
                }
            }
        } catch (IOException e) {
            System.out.println("Не удалось прочитать файл со счётом: " + e.getMessage());
        }
        return records;
    }
}
