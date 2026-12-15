import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Task08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Set<String> used = new HashSet<>();
        int player = 1;
        char requiredChar = 0;

        System.out.println("Игра в слова! Введите 'стоп', чтобы сдаться.");
        while (true) {
            System.out.print("Игрок " + player + ", введите слово" +
                    (requiredChar != 0 ? " (на букву '" + requiredChar + "')" : "") + ": ");
            String word = sc.nextLine().trim().toLowerCase();

            if (word.equals("стоп")) {
                System.out.println("Игрок " + player + " сдался. Победил игрок " + (player == 1 ? 2 : 1) + "!");
                break;
            }
            if (word.isEmpty()) {
                System.out.println("Слово не может быть пустым!");
                continue;
            }
            if (requiredChar != 0 && word.charAt(0) != requiredChar) {
                System.out.println("Слово должно начинаться на букву '" + requiredChar + "'!");
                continue;
            }
            if (!used.add(word)) {
                System.out.println("Это слово уже было названо! Назовите другое.");
                continue;
            }

            char last = word.charAt(word.length() - 1);
            if ((last == 'ь' || last == 'ъ' || last == 'ы') && word.length() > 1) {
                last = word.charAt(word.length() - 2);
            }
            requiredChar = last;
            player = (player == 1) ? 2 : 1;
        }
    }
}
