import java.io.IOException;
import java.util.Scanner;

public class UI {
    private static final Scanner scanner = new Scanner(System.in);

    private static final String MAIN_MENU_STRING = """
===============[MENU]===============

  1. Play
  2. Stats
  0. Exit
  
>>\s""";

    public static int mainMenu() {
        clearConsole();
        System.out.print(MAIN_MENU_STRING);

        int _userInput;
        
        try {
            _userInput = Integer.parseInt(input());
        } catch (NumberFormatException | NullPointerException e) {
            clearConsole();
            System.out.println("Invalid input!");
            input();
            
        }
    }

    public static String input() {
        return scanner.nextLine();
    }

    public static String input(String str) {

        if (!(str.isBlank() || str.isEmpty())) {
            System.out.print(str);
        }
        
        return input();
    }

    public static void end() {
        System.out.println("\nPress ENTER to exit...");
        scanner.nextLine();

        closeScanner();
    }

    private static void closeScanner() {
        scanner.close();
    }

    
    public static void clearConsole() {
        try {
            String operatingSystem = System.getProperty("os.name");
            
            if (operatingSystem.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("/bin/bash", "-c", "clear").inheritIO().start().waitFor();
            }
        } catch (IOException | InterruptedException e) {
            System.err.println(e.toString());
        }
    }
}