import java.util.Random;
import java.util.Scanner;

public class Task12 {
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

            int user = 0;
            while (user < 1 || user > 10) {
                System.out.print("Ваш ход (введите число от 1 до 10): ");
                if (sc.hasNextInt()) {
                    user = sc.nextInt();
                } else {
                    sc.next();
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
