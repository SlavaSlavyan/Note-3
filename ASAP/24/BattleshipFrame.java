import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class BattleshipFrame extends JFrame {
    private final BoardModel playerBoard = new BoardModel();
    private final BoardModel botBoard = new BoardModel();
    private final JButton[][] playerBtns = new JButton[BoardModel.SIZE][BoardModel.SIZE];
    private final JButton[][] botBtns = new JButton[BoardModel.SIZE][BoardModel.SIZE];

    private final JLabel statusLabel = new JLabel("Расставьте корабли или нажмите «Случайно»", SwingConstants.CENTER);
    private final JButton orientBtn = new JButton("Ориентация: Горизонтально");
    private boolean horizontal = true;
    private boolean gameStarted = false;
    private boolean gameOver = false;
    private final Random random = new Random();

    public BattleshipFrame() {
        super("Морской бой (12×12)");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(980, 560);
        setLayout(new BorderLayout(10, 10));

        JPanel top = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 6));
        statusLabel.setFont(new Font("Arial", Font.BOLD, 15));
        JButton randomBtn = new JButton("Расставить случайно");
        JButton resetBtn = new JButton("Новая игра");

        orientBtn.addActionListener(e -> {
            horizontal = !horizontal;
            orientBtn.setText("Ориентация: " + (horizontal ? "Горизонтально" : "Вертикально"));
        });
        randomBtn.addActionListener(e -> {
            if (gameStarted) return;
            playerBoard.placeFleetRandomly();
            startGame();
        });
        resetBtn.addActionListener(e -> resetGame());

        top.add(orientBtn);
        top.add(randomBtn);
        top.add(resetBtn);
        add(top, BorderLayout.NORTH);

        JPanel boards = new JPanel(new GridLayout(1, 2, 20, 0));
        boards.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
        boards.add(createGridPanel("Ваше поле", playerBtns, true));
        boards.add(createGridPanel("Поле бота", botBtns, false));
        add(boards, BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);

        resetGame();
        setLocationRelativeTo(null);
    }

    private JPanel createGridPanel(String title, JButton[][] btns, boolean isPlayer) {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBorder(BorderFactory.createTitledBorder(title));
        JPanel grid = new JPanel(new GridLayout(BoardModel.SIZE, BoardModel.SIZE, 1, 1));
        for (int r = 0; r < BoardModel.SIZE; r++) {
            for (int c = 0; c < BoardModel.SIZE; c++) {
                JButton b = new JButton("");
                b.setMargin(new Insets(0, 0, 0, 0));
                b.setFont(new Font("Arial", Font.BOLD, 12));
                b.setFocusPainted(false);
                int row = r, col = c;
                if (isPlayer) b.addActionListener(e -> onPlayerBoardClick(row, col));
                else b.addActionListener(e -> onBotBoardClick(row, col));
                btns[r][c] = b;
                grid.add(b);
            }
        }
        wrapper.add(grid, BorderLayout.CENTER);
        return wrapper;
    }

    private void resetGame() {
        playerBoard.clear();
        botBoard.placeFleetRandomly();
        gameStarted = false;
        gameOver = false;
        updateStatusForPlacement();
        refreshBoards();
    }

    private void updateStatusForPlacement() {
        int placed = playerBoard.getPlacedCount();
        if (placed < BoardModel.FLEET.length) {
            statusLabel.setText("Поставьте корабль длиной " + BoardModel.FLEET[placed] + " (или нажмите «Расставить случайно»)");
        }
    }

    private void startGame() {
        gameStarted = true;
        statusLabel.setText("Игра началась! Ваш ход — стреляйте по полю бота.");
        refreshBoards();
    }

    private void onPlayerBoardClick(int r, int c) {
        if (gameStarted || gameOver) return;
        int idx = playerBoard.getPlacedCount();
        if (idx >= BoardModel.FLEET.length) return;
        int len = BoardModel.FLEET[idx];
        if (!playerBoard.placeShip(r, c, len, horizontal)) {
            statusLabel.setText("Сюда поставить корабль длиной " + len + " нельзя!");
            return;
        }
        if (playerBoard.getPlacedCount() == BoardModel.FLEET.length) {
            startGame();
        } else {
            updateStatusForPlacement();
            refreshBoards();
        }
    }

    private void onBotBoardClick(int r, int c) {
        if (!gameStarted || gameOver) return;
        int res = botBoard.shoot(r, c);
        if (res == -1) return;
        refreshBoards();

        if (botBoard.allShipsSunk()) {
            gameOver = true;
            statusLabel.setText("Победа! Вы уничтожили весь флот бота!");
            JOptionPane.showMessageDialog(this, "Вы победили!");
            return;
        }
        if (res > 0) {
            statusLabel.setText(res == 2 ? "Корабль бота уничтожен! Ваш ход снова." : "Попадание! Ваш ход снова.");
            return;
        }

        // Ход бота
        botTurn();
    }

    private void botTurn() {
        while (!gameOver) {
            int r = random.nextInt(BoardModel.SIZE);
            int c = random.nextInt(BoardModel.SIZE);
            int res = playerBoard.shoot(r, c);
            if (res == -1) continue;
            refreshBoards();
            if (playerBoard.allShipsSunk()) {
                gameOver = true;
                statusLabel.setText("Поражение! Бот уничтожил ваш флот.");
                JOptionPane.showMessageDialog(this, "Бот победил!");
                return;
            }
            if (res == 0) {
                statusLabel.setText("Бот промахнулся. Ваш ход!");
                break;
            }
        }
    }

    private void refreshBoards() {
        for (int r = 0; r < BoardModel.SIZE; r++) {
            for (int c = 0; c < BoardModel.SIZE; c++) {
                styleButton(playerBtns[r][c], playerBoard.getCell(r, c), true);
                styleButton(botBtns[r][c], botBoard.getCell(r, c), gameOver);
            }
        }
    }

    private void styleButton(JButton b, CellState st, boolean revealShips) {
        switch (st) {
            case EMPTY -> { b.setText(""); b.setBackground(new Color(225, 240, 255)); }
            case SHIP -> {
                b.setText("");
                b.setBackground(revealShips ? new Color(100, 140, 180) : new Color(225, 240, 255));
            }
            case MISS -> { b.setText("*"); b.setBackground(Color.LIGHT_GRAY); }
            case HIT -> { b.setText("X"); b.setBackground(Color.ORANGE); }
            case SUNK -> { b.setText("X"); b.setBackground(Color.RED); }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BattleshipFrame().setVisible(true));
    }
}
