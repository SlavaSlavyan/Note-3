import java.util.Scanner;

public class MainStringUtils {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите строку: ");
        String s = sc.nextLine();
        System.out.print("Введите вторую строку (для анаграммы): ");
        String b = sc.nextLine();
        System.out.print("Введите max для truncate: ");
        int max = sc.nextInt();
        System.out.print("Введите n для repeat: ");
        int n = sc.nextInt();

        System.out.println("reverse: " + StringUtils.reverse(s));
        System.out.println("isPalindrome: " + StringUtils.isPalindrome(s));
        System.out.println("countVowels: " + StringUtils.countVowels(s));
        System.out.println("countWords: " + StringUtils.countWords(s));
        System.out.println("capitalize: " + StringUtils.capitalize(s));
        System.out.println("truncate: " + StringUtils.truncate(s, max));
        System.out.println("removeSpaces: " + StringUtils.removeSpaces(s));
        System.out.println("isAnagram: " + StringUtils.isAnagram(s, b));
        System.out.println("repeat: " + StringUtils.repeat(s, n));
    }
}
