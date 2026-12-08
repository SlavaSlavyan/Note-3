import java.awt.*;
import javax.swing.*;

public class GUI extends JFrame {
    private final JButton[][] buttons = new JButton[3][3];
    private final JLabel statusLabel;
    private boolean isXTurn = true;
    private boolean gameActive = true;

    private String getCellLabelText(Cell cell) {
        return switch (cell) {
            case Cell.O -> "0";
            case Cell.X -> "X";
            default -> "";
        };
    }

    private String getStatusLabelText(Player player, WinStatus winStatus) {

        switch (winStatus) {
            case WinStatus.NONE -> {
                String result;

                switch (player) {
                    case Player.O -> result ="Ход: 0";
                    case Player.X -> result ="Ход: X";
                    default -> throw new AssertionError();
                }

                return result;
            }
            case WinStatus.DRAW -> { return "DRAW"; }
            case WinStatus.O -> { return "Player 0 win!"; }
            case WinStatus.X -> { return "Player X win!"; }
            default -> throw new AssertionError();
        }
    }

    private JLabel getStatusLabel() {
        Player player = Game.getPlayer();
        String text;

        switch (player) {
            case Player.O -> text = "Ход: 0";
            case Player.X -> text = "Ход: X";
            default -> throw new AssertionError();
        }
    
        return new JLabel(text, SwingConstants.CENTER);
    }

    public GUI() {
        setTitle("Крестики-нолики");
        setSize(400, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Центрирование окна
        setLayout(new BorderLayout());
        setResizable(false);

        
        // 1. Верхняя панель со статусом игры
        statusLabel = getStatusLabel();
        statusLabel.setFont(new Font("Arial", Font.BOLD, 18));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(statusLabel, BorderLayout.NORTH);

        // 2. Центральная панель с игровым полем 3x3
        JPanel boardPanel = new JPanel(new GridLayout(3, 3, 5, 5));
        boardPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        Font buttonFont = new Font("Arial", Font.BOLD, 48);
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {

                final int pos = row * 3 + col;

                JButton btn = new JButton("");
                btn.setFont(buttonFont);
                btn.setFocusPainted(false);
                
                // Обработка нажатия на клетку
                btn.addActionListener(e -> handleCellClick(btn, pos));
                
                buttons[row][col] = btn;
                boardPanel.add(btn);
            }
        }
        add(boardPanel, BorderLayout.CENTER);

        // 3. Нижняя панель с дополнительными кнопками
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        
        JButton startButton = new JButton("Начать заново");
        startButton.setFont(new Font("Arial", Font.PLAIN, 14));
        startButton.addActionListener(e -> resetGame());

        JButton exitButton = new JButton("Выход");
        exitButton.setFont(new Font("Arial", Font.PLAIN, 14));
        exitButton.addActionListener(e -> System.exit(0));

        controlPanel.add(startButton);
        controlPanel.add(exitButton);
        add(controlPanel, BorderLayout.SOUTH);
    }

    private void handleCellClick(JButton btn, int pos) {

        System.out.println(pos);

        if (Game.makeMove(pos)) {
            btn.setText(getCellLabelText(Board.getCell(pos)));
            statusLabel.setText(getStatusLabelText(Game.getPlayer(), Game.getWinStatus()));
        }
    }

    private void resetGame() {
        Game.reloadGame();

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                buttons[row][col].setText("");
            }
        }
        statusLabel.setText(getStatusLabelText(Game.getPlayer(), Game.getWinStatus()));
    }

    /* 
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new GUI().setVisible(true);
        });
    } 
    */
}
