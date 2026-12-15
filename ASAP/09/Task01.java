import java.util.Scanner;

public class Task01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите балл (0-100): ");
        try {
            int score = Integer.parseInt(sc.nextLine().trim());
            if (score < 0 || score > 100) {
                throw new IllegalArgumentException("Балл должен быть в диапазоне от 0 до 100.");
            }
            char grade = score >= 90 ? 'A' : score >= 80 ? 'B' : score >= 70 ? 'C' : score >= 60 ? 'D' : 'F';
            System.out.println("Ваша оценка: " + grade);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: нужно ввести целое число.");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
