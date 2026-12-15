import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class MemoryGameFrame extends JFrame {
    private final MemoryGameModel model = new MemoryGameModel();
    private final JButton[] buttons = new JButton[16];
    private final JLabel infoLabel = new JLabel("Ходов: 0   Пары: 0/8   Время: 0 с");
    private final JLabel statusLabel = new JLabel("Выберите карточку.", SwingConstants.CENTER);
    private final Map<String, ImageIcon> iconCache = new HashMap<>();

    private int elapsedSeconds = 0;
    private Timer gameTimer;
    private boolean locked = false;

    public MemoryGameFrame() {
        super("Игра Найди пару - Моско");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 580);
        setLayout(new BorderLayout(8, 8));

        JPanel top = new JPanel(new BorderLayout(10, 0));
        top.setBorder(BorderFactory.createEmptyBorder(8, 12, 4, 12));
        infoLabel.setFont(new Font("Arial", Font.BOLD, 15));
        JButton newGameBtn = new JButton("Новая игра");
        newGameBtn.addActionListener(e -> startNewGame());
        top.add(infoLabel, BorderLayout.CENTER);
        top.add(newGameBtn, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(4, 4, 8, 8));
        grid.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
        for (int i = 0; i < 16; i++) {
            JButton btn = new JButton();
            btn.setFocusPainted(false);
            int idx = i;
            btn.addActionListener(e -> onCardClick(idx));
            buttons[i] = btn;
            grid.add(btn);
        }
        add(grid, BorderLayout.CENTER);

        statusLabel.setFont(new Font("Arial", Font.BOLD, 14));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(4, 0, 10, 0));
        add(statusLabel, BorderLayout.SOUTH);

        gameTimer = new Timer(1000, e -> {
            elapsedSeconds++;
            updateInfo();
        });

        startNewGame();
        setLocationRelativeTo(null);
    }

    private ImageIcon getIcon(String path) {
        return iconCache.computeIfAbsent(path, p -> {
            ImageIcon raw = new ImageIcon(p);
            Image scaled = raw.getImage().getScaledInstance(76, 76, Image.SCALE_SMOOTH);
            return new ImageIcon(scaled);
        });
    }

    private void startNewGame() {
        model.reset();
        elapsedSeconds = 0;
        locked = false;
        gameTimer.restart();
        statusLabel.setText("Выберите карточку.");
        refreshBoard();
    }

    private void onCardClick(int idx) {
        if (locked || model.isWon()) return;
        int res = model.selectCard(idx);
        if (res == 0) return;

        refreshBoard();
        if (res == 1) {
            statusLabel.setText("Открыта первая карточка. Выберите вторую.");
        } else if (res == 2) {
            if (model.isWon()) {
                gameTimer.stop();
                statusLabel.setText("Победа! Все пары найдены за " + model.getMoves() + " ходов (" + elapsedSeconds + " с).");
                JOptionPane.showMessageDialog(this,
                    "Поздравляем! Вы нашли все пары за " + model.getMoves() + " ходов и " + elapsedSeconds + " сек.",
                    "Победа", JOptionPane.INFORMATION_MESSAGE);
            } else {
                statusLabel.setText("Пара найдена! Выберите следующую карточку.");
            }
        } else if (res == 3) {
            locked = true;
            statusLabel.setText("Не совпало...");
            Timer hideTimer = new Timer(1000, e -> {
                model.hideMismatch();
                locked = false;
                statusLabel.setText("Выберите карточку.");
                refreshBoard();
            });
            hideTimer.setRepeats(false);
            hideTimer.start();
        }
    }

    private void updateInfo() {
        infoLabel.setText("Ходов: " + model.getMoves() +
                "   Пары: " + model.getMatchedPairs() + "/" + model.getTotalPairs() +
                "   Время: " + elapsedSeconds + " с");
    }

    private void refreshBoard() {
        updateInfo();
        for (int i = 0; i < model.getSize(); i++) {
            Card c = model.getCard(i);
            JButton b = buttons[i];
            if (c.isMatched()) {
                b.setIcon(getIcon(c.getImagePath()));
                b.setBackground(new Color(175, 235, 175));
            } else if (c.isRevealed()) {
                b.setIcon(getIcon(c.getImagePath()));
                b.setBackground(Color.WHITE);
            } else {
                b.setIcon(null);
                b.setBackground(new Color(55, 115, 200));
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MemoryGameFrame().setVisible(true));
    }
}
