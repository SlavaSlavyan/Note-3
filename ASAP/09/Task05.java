import java.util.Scanner;

public class Task05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Выберите операцию (+, -, *, /): ");
            String op = sc.nextLine().trim();
            System.out.print("Введите первое целое число: ");
            int a = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Введите второе целое число: ");
            int b = Integer.parseInt(sc.nextLine().trim());

            switch (op) {
                case "+" -> System.out.println("Результат: " + (a + b));
                case "-" -> System.out.println("Результат: " + (a - b));
                case "*" -> System.out.println("Результат: " + (a * b));
                case "/" -> {
                    if (b == 0) throw new ArithmeticException("Деление на ноль невозможно.");
                    System.out.println("Результат: " + ((double) a / b));
                }
                default -> throw new IllegalArgumentException("Неизвестная операция: " + op);
            }
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: введено не целое число.");
        } catch (ArithmeticException | IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
