import java.util.Scanner;

public class Task03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Введите a: ");
            double a = Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
            if (a == 0) {
                throw new IllegalArgumentException("Коэффициент a не может быть равен нулю.");
            }
            System.out.print("Введите b: ");
            double b = Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
            System.out.print("Введите c: ");
            double c = Double.parseDouble(sc.nextLine().trim().replace(',', '.'));

            double d = b * b - 4 * a * c;
            System.out.printf("Дискриминант D = %.2f%n", d);
            if (d > 0) System.out.println("Два корня");
            else if (d == 0) System.out.println("Один корень");
            else System.out.println("Корней нет");
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: введите корректные вещественные числа.");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } finally {
            System.out.println("Завершено");
        }
    }
}
