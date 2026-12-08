public class Game {
    private static WinStatus winStatus = WinStatus.NONE;
    private static Player player = Player.X;

    public static void reloadGame() {
        winStatus = WinStatus.NONE;
        player = Player.X;
        Board.clearCells();
    }

    public static boolean makeMove(int cell) {

        System.out.println("move");

        if (winStatus != WinStatus.NONE) {
            return false;
        }

        try {
            Board.makeMove(cell, player);
            winStatus = Board.checkWin();
            
            if (winStatus == WinStatus.NONE) {
                nextPlayer();
            }

            return true;
            
        } catch (IllegalMoveException e) {
            System.out.println(e.toString());
            return false;
        }
    }

    public static Player getPlayer() {
        return player;
    }

    public static WinStatus getWinStatus() {
        return winStatus;
    }

    private static void nextPlayer() {
        if (player == Player.O) {
            player = Player.X;
        }
        else {
            player = Player.O;
        }
    }
}
