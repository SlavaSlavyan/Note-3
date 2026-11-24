import java.util.Random;

public class Game {
    private static final Random random = new Random();
    private static final int CHOSEN_NUMBER = random.nextInt(1, 101);
    private static int attempts = 0;

    public static boolean takeGuess(int userGuess) {
        int d = Math.abs(userGuess - CHOSEN_NUMBER);

        attempts++;

        if (d == 0) {
            System.out.println("You get it!");
            return true;
        }
        else if (d <= 5) {
            System.out.println("Hot!");
        }
        else if (d <= 15) {
            System.out.println("Warm.");
        }
        else {
            System.out.println("Cold :(");
        }

        return false;
    }

    public static void printStats() {
        System.out.println("You had " + attempts + " to find number.");
    }
}
