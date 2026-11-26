import java.io.IOException;
import java.util.Scanner;

public class UI {
    private static final Scanner scanner = new Scanner(System.in);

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
        input();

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