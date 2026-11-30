import javax.swing.*;
import java.awt.*;

public class App {
    // количество букв в имени + фамилии (замените на свои значения)
    private static final int NAME_LEN = 5;
    private static final int SURNAME_LEN = 7;
    private static final int MAX_CHARS = NAME_LEN + SURNAME_LEN;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Задание 2 и Фамилия");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridBagLayout()); // центрирование компонентов

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        // неизменяемый текст фиолетового цвета
        JLabel label = new JLabel("Неизменяемый фиолетовый текст");
        label.setForeground(Color.MAGENTA);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);

        // однострочное поле ввода с ограничением количества символов
        JTextField textField = new JTextField(MAX_CHARS);
        textField.setMaximumSize(textField.getPreferredSize());
        textField.setAlignmentX(Component.CENTER_ALIGNMENT);
        // ограничение ввода по количеству символов
        ((javax.swing.text.AbstractDocument) textField.getDocument())
                .setDocumentFilter(new javax.swing.text.DocumentFilter() {
                    @Override
                    public void insertString(FilterBypass fb, int offset, String string,
                                             javax.swing.text.AttributeSet attr) throws javax.swing.text.BadLocationException {
                        if (fb.getDocument().getLength() + string.length() <= MAX_CHARS) {
                            super.insertString(fb, offset, string, attr);
                        }
                    }
                });

        content.add(label);
        content.add(Box.createVerticalStrut(10));
        content.add(textField);

        frame.add(content);
        frame.pack(); // минимальный размер подобран автоматически
        frame.setLocationRelativeTo(null); // по центру экрана
        frame.setVisible(true);
    }
}