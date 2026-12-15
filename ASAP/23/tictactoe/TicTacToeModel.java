public class TicTacToeModel {
    private final Cell[][] board = new Cell[3][3];
    private Cell currentPlayer;
    private boolean gameOver;
    private Cell winner;
    private int[][] winningLine;

    public TicTacToeModel() {
        reset();
    }

    public void reset() {
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                board[r][c] = Cell.EMPTY;
        currentPlayer = Cell.X;
        gameOver = false;
        winner = Cell.EMPTY;
        winningLine = null;
    }

    public void makeMove(int r, int c) throws IllegalMoveException {
        if (gameOver) throw new IllegalMoveException("Игра уже окончена! Нажмите «Новая игра».");
        if (r < 0 || r >= 3 || c < 0 || c >= 3) throw new IllegalMoveException("Координаты вне поля.");
        if (board[r][c] != Cell.EMPTY) throw new IllegalMoveException("Эта клетка уже занята!");

        board[r][c] = currentPlayer;
        if (checkWin(currentPlayer)) {
            winner = currentPlayer;
            gameOver = true;
        } else if (isFull()) {
            gameOver = true;
        } else {
            currentPlayer = (currentPlayer == Cell.X) ? Cell.O : Cell.X;
        }
    }

    private boolean checkWin(Cell p) {
        int[][][] lines = {
            {{0,0},{0,1},{0,2}}, {{1,0},{1,1},{1,2}}, {{2,0},{2,1},{2,2}},
            {{0,0},{1,0},{2,0}}, {{0,1},{1,1},{2,1}}, {{0,2},{1,2},{2,2}},
            {{0,0},{1,1},{2,2}}, {{0,2},{1,1},{2,0}}
        };
        for (int[][] line : lines) {
            if (board[line[0][0]][line[0][1]] == p &&
                board[line[1][0]][line[1][1]] == p &&
                board[line[2][0]][line[2][1]] == p) {
                winningLine = line;
                return true;
            }
        }
        return false;
    }

    private boolean isFull() {
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                if (board[r][c] == Cell.EMPTY) return false;
        return true;
    }

    public Cell getCell(int r, int c) { return board[r][c]; }
    public Cell getCurrentPlayer() { return currentPlayer; }
    public boolean isGameOver() { return gameOver; }
    public Cell getWinner() { return winner; }
    public int[][] getWinningLine() { return winningLine; }
}
