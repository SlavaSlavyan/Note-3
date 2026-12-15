import java.io.IOException;
import java.io.RandomAccessFile;

public class RandomAccessDemo {
    public static void main(String[] args) {
        try (RandomAccessFile file = new RandomAccessFile("numbers.dat", "rw")) {
            file.writeInt(100);
            file.writeInt(200);
            file.writeInt(300);
            System.out.println("Записано 3 числа");

            file.seek(4);
            System.out.println("Второе число: " + file.readInt());

            file.seek(0);
            System.out.println("Первое число: " + file.readInt());

            file.seek(8);
            file.writeInt(999);

            file.seek(8);
            System.out.println("Новое третье: " + file.readInt());
        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
