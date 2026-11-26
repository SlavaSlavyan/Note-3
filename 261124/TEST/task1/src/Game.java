import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class Game {
    private static final Random random = new Random();
    private static final String CHOSEN_STRING = createChosenString();
    private static String userString = "****";
    private static final Set<Character> guessedSymbols = new HashSet<>();

    private static String createChosenString() {
        int[] numbers = {-1, -1, -1, -1};
        
        for (int i = 0; i < 4; i++) {
            numbers[i] = randomWithoutExcluded(0, 10, numbers);
        }

        String str = "";

        for (int num : numbers) {
            str += String.valueOf(num);
        }

        return str;
    }

    private static int randomWithoutExcluded(int min, int max, int[] excluded) {
        Set<Integer> set = new HashSet<>();

        for (int num : excluded) {
            set.add(num);
        }

        return randomWithoutExcluded(min, max, set);
    }

    private static int randomWithoutExcluded(int min, int max, Set<Integer> excluded) {
        int number;

        do {
            number = random.nextInt(min, max);
        } while (excluded.contains(number));

        return number;
    }

    public static void takeGuess() {
        String _userInput = input();

        
    }

    private static String input() {

        while (true) { 
            UI.clearConsole();
            System.out.print("Numbers >> " + userString + "> ");

            String _userInput = UI.input();
            UI.clearConsole();

            if (_userInput.isBlank() || _userInput.isEmpty()) {
                System.out.println("Input cannot be empty!");
                UI.input();
                continue;
            }
            if (_userInput.length() != 4) {
                System.out.println("Length of input needs to be 4!");
                UI.input();
                continue;
            }

            boolean isDigits = true;
            
            for (int i = 0; i < 4; i++) {
                if (!Character.isDigit(_userInput.charAt(i))) {
                    isDigits = false;
                    break;
                }
            }
            
            if (!isDigits) {
                System.out.println("Input needs to be only digits!");
                UI.input();
                continue;
            }

            return _userInput;
        }
    }
}
