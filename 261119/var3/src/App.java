import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Player player1 = new HumanPlayer("Игрок 1", Symbol.X, scanner);
        Player player2 = new HumanPlayer("Игрок 2", Symbol.O, scanner);
        new Game(player1, player2).start();
    }
}