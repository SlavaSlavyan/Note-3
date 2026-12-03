public class Main {
    public static void main(String[] args) {
        new GameController(new ConsoleReader(), new ScoreStorage("score.txt")).start();
    }
}
