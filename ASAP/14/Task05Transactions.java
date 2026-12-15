import java.io.IOException;
import java.io.RandomAccessFile;

public class Task05Transactions {
    private static final String FILE = "transactions.dat";
    private static final int RECORD_SIZE = 12; // int (4) + double (8)

    public static void addTransaction(int id, double amount) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(FILE, "rw")) {
            raf.seek(raf.length());
            raf.writeInt(id);
            raf.writeDouble(amount);
        }
    }

    public static String getTransaction(int index) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(FILE, "r")) {
            raf.seek((long) index * RECORD_SIZE);
            int id = raf.readInt();
            double amount = raf.readDouble();
            return "id=" + id + ", сумма=" + amount;
        }
    }

    public static void updateAmount(int index, double newAmount) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(FILE, "rw")) {
            raf.seek((long) index * RECORD_SIZE + 4); // пропускаем id (4 байта)
            raf.writeDouble(newAmount);
        }
    }

    public static int count() throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(FILE, "r")) {
            return (int) (raf.length() / RECORD_SIZE);
        }
    }

    public static void main(String[] args) {
        try {
            try (RandomAccessFile raf = new RandomAccessFile(FILE, "rw")) {
                raf.setLength(0);
            }
            addTransaction(1, 100.0);
            addTransaction(2, 200.0);
            addTransaction(3, 300.0);
            addTransaction(4, 400.0);
            addTransaction(5, 500.0);

            System.out.println("Всего транзакций: " + count());
            System.out.println("3-я транзакция: " + getTransaction(2));

            updateAmount(1, 250.0);

            System.out.println("После обновления 2-й:");
            for (int i = 0; i < count(); i++) {
                System.out.println((i + 1) + ": " + getTransaction(i));
            }
        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
