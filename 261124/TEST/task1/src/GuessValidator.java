/** Проверка ввода игрока. */
public class GuessValidator {
    /** Возвращает текст ошибки или null, если ввод корректен. */
    public String validate(String input) {
        if (input == null) {
            return "Пустой ввод.";
        }
        String s = input.trim();
        if (s.length() != SecretNumber.LENGTH) {
            return "Нужно ввести ровно " + SecretNumber.LENGTH + " цифры.";
        }
        boolean[] seen = new boolean[10];
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') {
                return "Допустимы только цифры.";
            }
            if (seen[c - '0']) {
                return "Цифры не должны повторяться.";
            }
            seen[c - '0'] = true;
        }
        return null;
    }
}
