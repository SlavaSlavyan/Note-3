import java.util.Scanner;

public class Task04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите строку: ");
        String s = sc.nextLine();
        String result = s.replace('а', 'о').replace('н', 'е')
                         .replace('А', 'О').replace('Н', 'Е');
        System.out.println("Результат: " + result);
    }
}
