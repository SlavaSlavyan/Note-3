/** Одна партия: играется до 3 побед игрока или компьютера. */
public class Match {
    public static final int WINS_NEEDED = 3;

    private int playerScore;
    private int computerScore;
    private Move lastComputerMove;

    /** Играет раунд: компьютер выбирает ход случайно. Ничья очков не даёт. */
    public RoundResult playRound(Move playerMove) {
        lastComputerMove = Move.random();
        if (playerMove == lastComputerMove) {
            return RoundResult.DRAW;
        }
        if (playerMove.beats(lastComputerMove)) {
            playerScore++;
            return RoundResult.WIN;
        }
        computerScore++;
        return RoundResult.LOSE;
    }

    public boolean isOver() {
        return playerScore >= WINS_NEEDED || computerScore >= WINS_NEEDED;
    }

    public boolean playerWon() {
        return playerScore >= WINS_NEEDED;
    }

    public Move getLastComputerMove() {
        return lastComputerMove;
    }

    public int getPlayerScore() {
        return playerScore;
    }

    public int getComputerScore() {
        return computerScore;
    }
}
