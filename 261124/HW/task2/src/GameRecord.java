import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/** Запись об одной сыгранной партии (одна строка в файле). */
public class GameRecord {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final String SEPARATOR = ";";

    private final LocalDateTime time;
    private final int playerScore;
    private final int computerScore;

    public GameRecord(LocalDateTime time, int playerScore, int computerScore) {
        this.time = time;
        this.playerScore = playerScore;
        this.computerScore = computerScore;
    }

    public static GameRecord of(Match match) {
        return new GameRecord(LocalDateTime.now(), match.getPlayerScore(), match.getComputerScore());
    }

    public int getPlayerScore() {
        return playerScore;
    }

    public int getComputerScore() {
        return computerScore;
    }

    public boolean playerWon() {
        return playerScore > computerScore;
    }

    public String toLine() {
        return time.format(FORMAT) + SEPARATOR + playerScore + SEPARATOR + computerScore;
    }

    /** Разбирает строку файла. Возвращает null, если строка повреждена. */
    public static GameRecord fromLine(String line) {
        if (line == null) {
            return null;
        }
        String[] parts = line.trim().split(SEPARATOR);
        if (parts.length != 3) {
            return null;
        }
        try {
            LocalDateTime time = LocalDateTime.parse(parts[0], FORMAT);
            int player = Integer.parseInt(parts[1].trim());
            int computer = Integer.parseInt(parts[2].trim());
            if (player < 0 || computer < 0) {
                return null;
            }
            return new GameRecord(time, player, computer);
        } catch (DateTimeParseException | NumberFormatException e) {
            return null;
        }
    }

    public String describe(int number) {
        return "Игра " + number + " (" + time.format(FORMAT) + "): игрок " + playerScore + " : "
                + computerScore + " компьютер — победил " + (playerWon() ? "игрок" : "компьютер");
    }
}
