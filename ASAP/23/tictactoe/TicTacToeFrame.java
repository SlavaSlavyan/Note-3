import javax.swing.*;
import java.awt.*;

public class TicTacToeFrame extends JFrame {
    private final TicTacToeModel model = new TicTacToeModel();
    private final JButton[][] buttons = new JButton[3][3];
    private final JLabel statusLabel = new JLabel("Ход: X", SwingConstants.CENTER);

    public TicTacToeFrame() {
        super("Крестики-нолики (ООП)");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(360, 440);
        setLayout(new BorderLayout(8, 8));

        statusLabel.setFont(new Font("Arial", Font.BOLD, 20));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 5, 0));
        add(statusLabel, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(3, 3, 6, 6));
        grid.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                JButton btn = new JButton("");
                btn.setFont(new Font("Arial", Font.BOLD, 44));
                btn.setFocusPainted(false);
                int row = r, col = c;
                btn.addActionListener(e -> onCellClick(row, col));
                buttons[r][c] = btn;
                grid.add(btn);
            }
        }
        add(grid, BorderLayout.CENTER);

        JButton newGame = new JButton("Новая игра");
        newGame.setFont(new Font("Arial", Font.BOLD, 16));
        newGame.addActionListener(e -> {
            model.reset();
            refreshUI();
        });
        add(newGame, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
    }

    private void onCellClick(int r, int c) {
        try {
            model.makeMove(r, c);
            refreshUI();
            if (model.isGameOver()) {
                String msg = (model.getWinner() != Cell.EMPTY)
                        ? "Победил игрок " + model.getWinner() + "!"
                        : "Ничья!";
                JOptionPane.showMessageDialog(this, msg, "Игра окончена", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (IllegalMoveException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Недопустимый ход", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void refreshUI() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Cell cell = model.getCell(r, c);
                buttons[r][c].setText(cell == Cell.EMPTY ? "" : cell.name());
                buttons[r][c].setBackground(null);
                buttons[r][c].setEnabled(!model.isGameOver());
            }
        }
        int[][] winLine = model.getWinningLine();
        if (winLine != null) {
            for (int[] p : winLine) {
                buttons[p[0]][p[1]].setBackground(new Color(144, 238, 144));
            }
        }
        if (model.isGameOver()) {
            statusLabel.setText(model.getWinner() != Cell.EMPTY ? "Победа: " + model.getWinner() : "Ничья!");
        } else {
            statusLabel.setText("Ход: " + model.getCurrentPlayer());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TicTacToeFrame().setVisible(true));
    }
}
