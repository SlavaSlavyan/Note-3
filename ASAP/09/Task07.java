import java.util.Random;
import java.util.Scanner;

public class Task07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int sum = 0;
        System.out.println("Игра «Кто первый скажет 100?»");

        while (true) {
            int comp = rand.nextInt(10) + 1;
            sum += comp;
            System.out.println("Компьютер прибавил " + comp + ". Сумма: " + sum);
            if (sum >= 100) {
                System.out.println("Победил компьютер!");
                break;
            }

            int user;
            while (true) {
                System.out.print("Ваш ход (целое число от 1 до 10): ");
                try {
                    user = Integer.parseInt(sc.nextLine().trim());
                    if (user < 1 || user > 10) {
                        throw new IllegalArgumentException("Число должно быть от 1 до 10.");
                    }
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Ошибка: введите целое число!");
                } catch (IllegalArgumentException e) {
                    System.out.println("Ошибка: " + e.getMessage());
                }
            }
            sum += user;
            System.out.println("Вы прибавили " + user + ". Сумма: " + sum);
            if (sum >= 100) {
                System.out.println("Вы победили!");
                break;
            }
        }
    }
}
