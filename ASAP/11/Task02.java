public class Task02 {
    public static boolean isPalindrome(String s) {
        String clean = s.replaceAll("\s+", "").toLowerCase();
        return clean.equals(new StringBuilder(clean).reverse().toString());
    }

    public static void main(String[] args) {
        String[] tests = {"А роза упала на лапу Азора", "Шалаш", "Java"};
        for (String t : tests) {
            System.out.println(""" + t + "" -> " + isPalindrome(t));
        }
    }
}
