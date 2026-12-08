import java.util.List;

/** Меню и ход игры «Камень-ножницы-бумага». */
public class GameController {
    private final ConsoleReader reader;
    private final ScoreStorage storage;

    public GameController(ConsoleReader reader, ScoreStorage storage) {
        this.reader = reader;
        this.storage = storage;
    }

    public void start() {
        try {
            boolean running = true;
            while (running) {
                printMenu();
                String choice = reader.readLine("Ваш выбор: ").toLowerCase().replace('ё', 'е');
                switch (choice) {
                    case "1": case "играть":
                        playMatch();
                        break;
                    case "2": case "счет":
                        showScore();
                        break;
                    case "3": case "выход":
                        running = false;
                        break;
                    default:
                        System.out.println("Нет такого пункта меню. Введите 1, 2 или 3.");
                }
            }
            System.out.println("До встречи!");
        } catch (InputClosedException e) {
            System.out.println();
            System.out.println("Ввод завершён. До встречи!");
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("=== Камень-ножницы-бумага ===");
        System.out.println("1. Играть");
        System.out.println("2. Счёт");
        System.out.println("3. Выход");
    }

    private void playMatch() {
        Match match = new Match();
        System.out.println("Игра до " + Match.WINS_NEEDED + " побед. Вводите: камень / ножницы / бумага (или 1 / 2 / 3).");
        while (!match.isOver()) {
            Move playerMove = readMove();
            RoundResult result = match.playRound(playerMove);
            System.out.println("Компьютер выбрал: " + match.getLastComputerMove().getTitle());
            switch (result) {
                case WIN:
                    System.out.println("Раунд за вами!");
                    break;
                case LOSE:
                    System.out.println("Раунд за компьютером.");
                    break;
                default:
                    System.out.println("Ничья.");
            }
            System.out.println("Счёт: игрок " + match.getPlayerScore() + " : " + match.getComputerScore() + " компьютер");
        }
        System.out.println(match.playerWon() ? "Вы победили в игре!" : "Компьютер победил в игре.");
        System.out.println("Итоговый счёт: " + match.getPlayerScore() + " : " + match.getComputerScore());
        if (storage.save(GameRecord.of(match))) {
            System.out.println("Счёт записан в файл.");
        }
    }

    private Move readMove() {
        while (true) {
            Move move = Move.parse(reader.readLine("Ваш ход: "));
            if (move != null) {
                return move;
            }
            System.out.println("Не понял. Введите камень, ножницы или бумагу (либо 1, 2, 3).");
        }
    }

    private void showScore() {
        List<GameRecord> records = storage.loadAll();
        if (records.isEmpty()) {
            System.out.println("Счёт пуст.");
            return;
        }
        int playerWins = 0;
        int computerWins = 0;
        for (int i = 0; i < records.size(); i++) {
            GameRecord record = records.get(i);
            System.out.println(record.describe(i + 1));
            if (record.playerWon()) {
                playerWins++;
            } else {
                computerWins++;
            }
        }
        System.out.println("Всего игр: " + records.size() + ". Побед игрока: " + playerWins
                + ", побед компьютера: " + computerWins + ".");
    }
}
