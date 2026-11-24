public class App {
    public static void main(String[] args) throws Exception {
        while (true) { 
            int _userInput;

            try {
                _userInput = Integer.parseInt(UI.input("Number << "));
            } catch (NumberFormatException | NullPointerException e) {
                System.out.println("Invalid input!");
                continue;
            }
            
            boolean result = Game.takeGuess(_userInput);

            if (result) {
                Game.printStats();
                break;
            }
        }

        UI.end();
    }
}
