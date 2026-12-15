public class Task07 {
    public static void main(String[] args) {
        String text = "съешь еЩё этих мЯгких фраНцузских бУлок, Да выпей же чаю";
        String[] words = text.split("\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            String w = words[i].toLowerCase();
            if (!w.isEmpty()) {
                sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1));
            }
            if (i < words.length - 1) sb.append(" ");
        }
        System.out.println(sb);
    }
}
