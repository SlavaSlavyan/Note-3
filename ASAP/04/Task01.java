import java.util.Scanner;

public class Task01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите пароль: ");
        String input = sc.nextLine();
        if ("a2s3d4".equals(input)) {
            System.out.println("Пароль верный!");
        } else {
            System.out.println("Неверный пароль.");
        }
    }
}
