import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Task03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите строку: ");
        String s = sc.nextLine().toLowerCase();
        Set<Character> letters = new HashSet<>();
        for (char c : s.toCharArray()) {
            if (Character.isLetter(c)) letters.add(c);
        }
        System.out.println("Уникальных букв: " + letters.size() + " " + letters);
    }
}
