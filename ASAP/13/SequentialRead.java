import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class SequentialRead {
    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(new FileReader("students.txt"))) {
            String line;
            int num = 1;
            while ((line = reader.readLine()) != null) {
                System.out.println(num + ": " + line);
                num++;
            }
        } catch (IOException e) {
            System.out.println("Ошибка чтения: " + e.getMessage());
        }
    }
}
