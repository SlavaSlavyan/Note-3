import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

/**
 * Задача 6. Проверка арифметического выражения на допустимость скобок (дек).
 *
 * Выражение содержит только скобки, числа и операции + - * /.
 * Проверяем:
 *  1) скобки расставлены правильно;
 *  2) перед '(' не стоит число (неявное умножение запрещено);
 *  3) после ')' не стоит число.
 * Дек используется как стек: addLast / pollLast.
 */
public class Main {

    static boolean isValid(String expr) {
        // убираем пробелы, чтобы "2 (3+4)" тоже считалось ошибкой
        String s = expr.replaceAll("\\s+", "");
        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == '(') {
                // перед открывающей скобкой не может быть число
                if (i > 0 && Character.isDigit(s.charAt(i - 1))) {
                    return false;
                }
                stack.addLast(c);
            } else if (c == ')') {
                if (stack.isEmpty()) {
                    return false; // закрывающая без открывающей
                }
                stack.pollLast();
                // после закрывающей скобки не может быть число
                if (i + 1 < s.length() && Character.isDigit(s.charAt(i + 1))) {
                    return false;
                }
            } else if (!Character.isDigit(c) && "+-*/".indexOf(c) < 0) {
                return false; // недопустимый символ
            }
        }
        return stack.isEmpty(); // все скобки должны быть закрыты
    }

    public static void main(String[] args) {
        String[] examples = {"(1+2)*3", "2*(3+4)", "2(3+4)", "(1+2)3", "((1+2))", "(1+2"};
        System.out.println("Примеры из задания:");
        for (String e : examples) {
            System.out.println("\"" + e + "\" → " + isValid(e));
        }

        System.out.println();
        System.out.println("Введите выражение (пустая строка — выход):");
        Scanner in = new Scanner(System.in);
        while (in.hasNextLine()) {
            String line = in.nextLine();
            if (line.trim().isEmpty()) {
                break;
            }
            System.out.println(isValid(line));
        }
    }
}
