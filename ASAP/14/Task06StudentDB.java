import java.io.IOException;
import java.io.RandomAccessFile;

public class Task06StudentDB {
    private static final String DATA_FILE = "students.dat";
    private static final String INDEX_FILE = "index.dat";
    private static final int NAME_LEN = 20;
    private static final int DATA_REC_SIZE = 4 + 4 + NAME_LEN * 2; // 48 байт
    private static final int INDEX_REC_SIZE = 4 + 8; // 12 байт

    private static void writeFixedString(RandomAccessFile raf, String s) throws IOException {
        StringBuilder sb = new StringBuilder(s);
        while (sb.length() < NAME_LEN) sb.append(' ');
        if (sb.length() > NAME_LEN) sb.setLength(NAME_LEN);
        raf.writeChars(sb.toString());
    }

    private static String readFixedString(RandomAccessFile raf) throws IOException {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < NAME_LEN; i++) sb.append(raf.readChar());
        return sb.toString().trim();
    }

    public static void addStudent(int id, int age, String name) throws IOException {
        long pos;
        try (RandomAccessFile data = new RandomAccessFile(DATA_FILE, "rw")) {
            pos = data.length();
            data.seek(pos);
            data.writeInt(id);
            data.writeInt(age);
            writeFixedString(data, name);
        }
        try (RandomAccessFile idx = new RandomAccessFile(INDEX_FILE, "rw")) {
            idx.seek(idx.length());
            idx.writeInt(id);
            idx.writeLong(pos);
        }
    }

    private static long findPosition(int targetId) throws IOException {
        try (RandomAccessFile idx = new RandomAccessFile(INDEX_FILE, "r")) {
            long count = idx.length() / INDEX_REC_SIZE;
            for (long i = 0; i < count; i++) {
                int id = idx.readInt();
                long pos = idx.readLong();
                if (id == targetId) return pos;
            }
        }
        return -1;
    }

    public static String findById(int id) throws IOException {
        long pos = findPosition(id);
        if (pos == -1) return "Студент с id=" + id + " не найден";
        try (RandomAccessFile data = new RandomAccessFile(DATA_FILE, "r")) {
            data.seek(pos);
            int sid = data.readInt();
            int age = data.readInt();
            String name = readFixedString(data);
            return "id=" + sid + ", name=" + name + ", age=" + age;
        }
    }

    public static void updateAge(int id, int newAge) throws IOException {
        long pos = findPosition(id);
        if (pos == -1) {
            System.out.println("Студент с id=" + id + " не найден");
            return;
        }
        try (RandomAccessFile data = new RandomAccessFile(DATA_FILE, "rw")) {
            data.seek(pos + 4); // пропускаем id
            data.writeInt(newAge);
        }
    }

    public static void printAll() throws IOException {
        try (RandomAccessFile data = new RandomAccessFile(DATA_FILE, "r")) {
            long count = data.length() / DATA_REC_SIZE;
            for (long i = 0; i < count; i++) {
                int id = data.readInt();
                int age = data.readInt();
                String name = readFixedString(data);
                System.out.println(id + ": " + name + " (" + age + ")");
            }
        }
    }

    public static void main(String[] args) {
        try {
            new RandomAccessFile(DATA_FILE, "rw").setLength(0);
            new RandomAccessFile(INDEX_FILE, "rw").setLength(0);

            addStudent(1, 20, "Аня");
            addStudent(2, 21, "Иван");
            addStudent(3, 19, "Оля");
            addStudent(4, 21, "Петя");
            addStudent(5, 22, "Маша");

            System.out.println("Найден: " + findById(3));
            updateAge(2, 23);
            System.out.println("Обновлён age для id=2: 23");
            System.out.println("Все студенты:");
            printAll();
        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
