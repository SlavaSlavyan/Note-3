import java.util.Arrays;

/**
 * Библиотека подпрограмм для работы со строками.
 */
public final class StringUtils {
    private static final String VOWELS = "аеёиоуыэюяaeiou";

    private StringUtils() {}

    public static String reverse(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    public static boolean isPalindrome(String s) {
        String clean = removeSpaces(s).toLowerCase();
        return clean.equals(reverse(clean));
    }

    public static int countVowels(String s) {
        int count = 0;
        for (char c : s.toLowerCase().toCharArray()) {
            if (VOWELS.indexOf(c) != -1) count++;
        }
        return count;
    }

    public static int countWords(String s) {
        String trimmed = s.trim();
        return trimmed.isEmpty() ? 0 : trimmed.split("\s+").length;
    }

    public static String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return Character.toUpperCase(s.charAt(0)) + s.substring(1).toLowerCase();
    }

    public static String truncate(String s, int max) {
        if (s.length() > max) return s.substring(0, Math.max(0, max));
        if (s.length() < max) return s + ".".repeat(max - s.length());
        return s;
    }

    public static String removeSpaces(String s) {
        return s.replaceAll("\s+", "");
    }

    public static boolean isAnagram(String a, String b) {
        char[] ca = removeSpaces(a).toLowerCase().toCharArray();
        char[] cb = removeSpaces(b).toLowerCase().toCharArray();
        Arrays.sort(ca);
        Arrays.sort(cb);
        return Arrays.equals(ca, cb);
    }

    public static String repeat(String s, int n) {
        return n <= 0 ? "" : s.repeat(n);
    }
}
