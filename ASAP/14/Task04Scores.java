import java.io.IOException;
import java.io.RandomAccessFile;

public class Task04Scores {
    private static final int NAME_LEN = 20;
    private static final int RECORD_SIZE = NAME_LEN * 2 + 4; // 44 байта

    private static void writeRecord(RandomAccessFile raf, String name, int score) throws IOException {
        StringBuilder sb = new StringBuilder(name);
        while (sb.length() < NAME_LEN) sb.append(' ');
        if (sb.length() > NAME_LEN) sb.setLength(NAME_LEN);
        raf.writeChars(sb.toString());
        raf.writeInt(score);
    }

    private static String readRecord(RandomAccessFile raf) throws IOException {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < NAME_LEN; i++) sb.append(raf.readChar());
        int score = raf.readInt();
        return sb.toString().trim() + " (" + score + ")";
    }

    public static void main(String[] args) {
        try (RandomAccessFile raf = new RandomAccessFile("scores.dat", "rw")) {
            raf.setLength(0);
            writeRecord(raf, "Аня", 100);
            writeRecord(raf, "Иван", 500);
            writeRecord(raf, "Оля", 300);

            raf.seek(RECORD_SIZE); // 2-я запись (индекс 1)
            System.out.println("Второй рекорд: " + readRecord(raf));

            raf.seek(2L * RECORD_SIZE); // 3-я запись (индекс 2)
            writeRecord(raf, "Новый", 999);

            System.out.println("После обновления:");
            raf.seek(0);
            int count = (int) (raf.length() / RECORD_SIZE);
            for (int i = 0; i < count; i++) {
                System.out.println((i + 1) + ". " + readRecord(raf));
            }
        } catch (IOException e) {
            System.out.println("Ошибка ввода-вывода: " + e.getMessage());
        }
    }
}
