
public class Game {
    private final Board board;
    private final Player player1;
    private final Player player2;
    private Player currentPlayer;

    public Game(Player player1, Player player2) {
        this.board = new Board();
        this.player1 = player1;
        this.player2 = player2;
        this.currentPlayer = player1;
    }

    public void start() {
        while (true) {
            board.print();
            Move move = currentPlayer.chooseMove(board);
            move.getCell().setSymbol(currentPlayer.getSymbol());

            if (hasWon(currentPlayer.getSymbol())) {
                board.print();
                System.out.println("Победил игрок " + currentPlayer.getName() + "!");
                break;
            }
            if (board.isFull()) {
                board.print();
                System.out.println("Ничья!");
                break;
            }
            switchPlayer();
        }
    }

    private void switchPlayer() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }

    private boolean hasWon(Symbol symbol) {
        int size = board.getSize();
        for (int i = 0; i < size; i++) {
            if (checkLine(symbol, board.getCell(i, 0), board.getCell(i, 1), board.getCell(i, 2))) return true;
            if (checkLine(symbol, board.getCell(0, i), board.getCell(1, i), board.getCell(2, i))) return true;
        }
        if (checkLine(symbol, board.getCell(0, 0), board.getCell(1, 1), board.getCell(2, 2))) return true;
        if (checkLine(symbol, board.getCell(0, 2), board.getCell(1, 1), board.getCell(2, 0))) return true;
        return false;
    }

    private boolean checkLine(Symbol symbol, Cell... cells) {
        for (Cell cell : cells)
            if (cell.getSymbol() != symbol) return false;
        return true;
    }
}