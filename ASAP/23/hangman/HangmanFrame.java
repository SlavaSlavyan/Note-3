import javax.swing.*;
import java.awt.*;

public class HangmanFrame extends JFrame {
    private final HangmanModel model = new HangmanModel();
    private final GallowsPane gallowsPane = new GallowsPane();
    private final JLabel wordLabel = new JLabel("", SwingConstants.CENTER);
    private final JLabel errorsLabel = new JLabel("", SwingConstants.CENTER);
    private final JLabel wrongLabel = new JLabel("", SwingConstants.CENTER);
    private final JTextField inputField = new JTextField(4);

    public HangmanFrame() {
        super("Виселица");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(420, 470);
        setLayout(new BorderLayout(10, 10));

        add(gallowsPane, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(3, 1, 5, 5));
        wordLabel.setFont(new Font("Monospaced", Font.BOLD, 26));
        errorsLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        wrongLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        wrongLabel.setForeground(Color.RED);
        center.add(wordLabel);
        center.add(errorsLabel);
        center.add(wrongLabel);
        add(center, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 10));
        JButton guessBtn = new JButton("Угадать");
        JButton newBtn = new JButton("Новая игра");

        bottom.add(new JLabel("Введите букву:"));
        bottom.add(inputField);
        bottom.add(guessBtn);
        bottom.add(newBtn);
        add(bottom, BorderLayout.SOUTH);

        guessBtn.addActionListener(e -> onGuess());
        inputField.addActionListener(e -> onGuess());
        newBtn.addActionListener(e -> {
            model.reset();
            refreshUI();
        });

        refreshUI();
        setLocationRelativeTo(null);
    }

    private void onGuess() {
        String text = inputField.getText().trim();
        inputField.setText("");
        try {
            if (text.length() != 1) {
                throw new InvalidGuessException("Нужно ввести ровно одну русскую букву!");
            }
            model.guess(text.charAt(0));
            refreshUI();
            if (model.isWon()) {
                JOptionPane.showMessageDialog(this, "Победа! Вы отгадали слово: " + model.getSecretWord());
            } else if (model.isLost()) {
                JOptionPane.showMessageDialog(this, "Поражение! Загаданное слово: " + model.getSecretWord());
            }
        } catch (InvalidGuessException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Ошибка ввода", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void refreshUI() {
        gallowsPane.setErrors(model.getErrors());
        wordLabel.setText(model.getMaskedWord());
        int left = model.getMaxErrors() - model.getErrors();
        errorsLabel.setText("Ошибок: " + model.getErrors() + " из " + model.getMaxErrors() + " (осталось: " + left + ")");
        wrongLabel.setText("Буквы, которых нет в слове: " + model.getWrongLetters());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HangmanFrame().setVisible(true));
    }
}
