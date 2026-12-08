/** Одна партия «Морского боя». */
public class Game {
    private final Player human;
    private final Player computer;
    private final ScoreStorage storage;

    public Game(Player human, Player computer, ScoreStorage storage) {
        this.human = human;
        this.computer = computer;
        this.storage = storage;
    }

    public void play() {
        human.placeShips();
        computer.placeShips();
        System.out.println("\nКорабли расставлены. Игра начинается! Вы ходите первым.");
        System.out.println("Обозначения: X — попадание, o — промах, S — ваш корабль.\n");

        Player current = human;
        Player enemy = computer;
        while (true) {
            showBoards();
            Coordinate shot = current.chooseShot(enemy.getBoard());
            ShotResult result = enemy.getBoard().shoot(shot);
            System.out.println(current.getName() + " стреляет в " + shot + ": "
                    + (result == ShotResult.HIT ? "ПОПАДАНИЕ!" : "мимо."));

            if (enemy.getBoard().allSunk()) {
                finish(current);
                return;
            }
            // при попадании ход переходит к сопернику (ходят по очереди)
            Player tmp = current;
            current = enemy;
            enemy = tmp;
        }
    }

    private void showBoards() {
        System.out.println("--- Поле компьютера ---");
        System.out.println(computer.getBoard().render(false));
        System.out.println("--- Ваше поле ---");
        System.out.println(human.getBoard().render(true));
    }

    private void finish(Player winner) {
        showBoards();
        System.out.println("=== Победил: " + winner.getName() + "! ===\n");
        storage.save(winner.getName());
        storage.printScore(human.getName(), computer.getName());
    }
}
