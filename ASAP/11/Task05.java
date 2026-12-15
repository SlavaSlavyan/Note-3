import java.util.Scanner;

public class Task05 {
    private static final String VOWELS = "аеёиоуыэюяaeiou";
    private static final String CONSONANTS = "бвгджзйклмнпрстфхцчшщbcdfghjklmnpqrstvwxyz";

    public static int countVowels(String s) {
        int count = 0;
        for (char c : s.toLowerCase().toCharArray()) {
            if (VOWELS.indexOf(c) != -1) count++;
        }
        return count;
    }

    public static int countConsonants(String s) {
        int count = 0;
        for (char c : s.toLowerCase().toCharArray()) {
            if (CONSONANTS.indexOf(c) != -1) count++;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите строку: ");
        String s = sc.nextLine();
        System.out.println("Гласных: " + countVowels(s));
        System.out.println("Согласных: " + countConsonants(s));
    }
}
