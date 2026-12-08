public class Board {
    private static final Cell[] cells = new Cell[9];
    
    public static void clearCells() {
        for (int i = 0; i < cells.length; i++) {
            cells[i] = Cell.EMPTY;
        }
    }

    public static Cell[] getAllCells() {
        return cells;
    }

    public static Cell getCell(int id) {
        if (id < 0 || id >= cells.length) {
            throw new IndexOutOfBoundsException("Клетки " + id + " в `Board.cells` не существует.");
        }

        return cells[id];
    }

    public static void makeMove(int cell, Player player) {
        if (cell < 0 || cell >= cells.length) {
            throw new IndexOutOfBoundsException("Клетки " + cell + " в `Board.cells` не существует.");
        }

        if (cells[cell] != Cell.EMPTY) {
            throw new IllegalMoveException("Клетка " + cell + " в `Board.cells` занята.");
        }

        if (player == Player.O) {
            cells[cell] = Cell.O;
        }

        if (player == Player.X) {
            cells[cell] = Cell.X;
        }
    }

    private static WinStatus cellToWinStatus(Cell cell) {
        return switch (cell) {
            case Cell.O -> WinStatus.O;
            case Cell.X -> WinStatus.X;
            default -> WinStatus.NONE;
        };
    }

    public static WinStatus checkWin() {

        Cell[] players = {Cell.O, Cell.X};

        for (Cell player : players) {
            for (int i = 0; i < 3; i++) {
                if (cells[i] == player && cells[i + 3] == player && cells[i + 6] == player) {
                    return cellToWinStatus(player);
                }
                
                if (cells[3 * i] == player && cells[3 * i + 1] == player && cells[3 * i + 2] == player) {
                    return cellToWinStatus(player);
                }
            }

            if (cells[0] == player && cells[4] == player && cells[8] == player) {
                return cellToWinStatus(player);
            }

            if (cells[2] == player && cells[4] == player && cells[6] == player) {
                return cellToWinStatus(player);
            }
        }

        boolean full = true;

        for (Cell cell : cells) {
            if (cell != Cell.EMPTY) {
                full = false;
                break;
            }
        }

        if (full) {
            return WinStatus.DRAW;
        }

        return  WinStatus.NONE;
    }
}