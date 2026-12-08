public class Main {
    public static void main(String[] args) {
        ConsoleInput input = new ConsoleInput();
        ScoreStorage storage = new ScoreStorage("score.txt");
        System.out.println("=== МОРСКОЙ БОЙ 2.0 ===");
        System.out.println("Текущий счёт:");
        storage.printScore("Игрок", "Компьютер");
        try {
            do {
                new Game(new HumanPlayer("Игрок", input), new ComputerPlayer("Компьютер"), storage).play();
            } while (input.askYesNo("\nСыграть ещё раз? (да/нет): "));
        } catch (ConsoleInput.InputEndedException e) {
            System.out.println("\nВвод завершён. Выход из игры.");
        }
        System.out.println("Спасибо за игру!");
    }
}
