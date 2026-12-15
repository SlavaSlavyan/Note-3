import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class SequentialWrite {
    public static void main(String[] args) {
        String[] students = {"Аня", "Иван", "Оля", "Петя"};
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("students.txt"))) {
            for (String name : students) {
                writer.write(name);
                writer.newLine();
            }
            System.out.println("Записано " + students.length + " студентов");
        } catch (IOException e) {
            System.out.println("Ошибка записи: " + e.getMessage());
        }
    }
}
