import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;

public class RegistrationApp extends JFrame {
    private final JTextField emailField = new JTextField(20);
    private final JTextField firstNameField = new JTextField(20);
    private final JTextField lastNameField = new JTextField(20);
    private final JTextField patronymicField = new JTextField(20);
    private final JPasswordField passwordField = new JPasswordField(20);

    private final JLabel emailErr = createErrLabel();
    private final JLabel firstErr = createErrLabel();
    private final JLabel lastErr = createErrLabel();
    private final JLabel patrErr = createErrLabel();
    private final JLabel passErr = createErrLabel();
    private final JButton submitBtn = new JButton("Зарегистрироваться");

    public RegistrationApp() {
        super("Регистрация");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(460, 420);
        setLayout(new GridBagLayout());

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 10, 2, 10);
        g.fill = GridBagConstraints.HORIZONTAL;

        addRow(0, "Почта: *", emailField, emailErr, g);
        addRow(2, "Имя: *", firstNameField, firstErr, g);
        addRow(4, "Фамилия: *", lastNameField, lastErr, g);
        addRow(6, "Отчество:", patronymicField, patrErr, g);
        addRow(8, "Пароль: *", passwordField, passErr, g);

        g.gridx = 0; g.gridy = 10; g.gridwidth = 2; g.insets = new Insets(15, 40, 10, 40);
        submitBtn.setEnabled(false);
        add(submitBtn, g);

        DocumentListener dl = new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { validateAll(); }
            public void removeUpdate(DocumentEvent e) { validateAll(); }
            public void changedUpdate(DocumentEvent e) { validateAll(); }
        };
        emailField.getDocument().addDocumentListener(dl);
        firstNameField.getDocument().addDocumentListener(dl);
        lastNameField.getDocument().addDocumentListener(dl);
        patronymicField.getDocument().addDocumentListener(dl);
        passwordField.getDocument().addDocumentListener(dl);

        submitBtn.addActionListener(e -> {
            String fullName = (lastNameField.getText().trim() + " " + firstNameField.getText().trim() +
                    " " + patronymicField.getText().trim()).trim();
            JOptionPane.showMessageDialog(this, "Пользователь: " + fullName,
                    "Успешная регистрация", JOptionPane.INFORMATION_MESSAGE);
        });

        validateAll();
        setLocationRelativeTo(null);
    }

    private static JLabel createErrLabel() {
        JLabel l = new JLabel(" ");
        l.setForeground(Color.RED);
        l.setFont(new Font("Arial", Font.PLAIN, 11));
        return l;
    }

    private void addRow(int row, String title, JComponent field, JLabel err, GridBagConstraints g) {
        g.gridwidth = 1;
        g.gridx = 0; g.gridy = row; g.weightx = 0.25;
        add(new JLabel(title), g);
        g.gridx = 1; g.weightx = 0.75;
        add(field, g);
        g.gridx = 1; g.gridy = row + 1;
        add(err, g);
    }

    private void validateAll() {
        boolean ok = true;

        String email = emailField.getText().trim();
        int at = email.indexOf('@');
        if (email.isEmpty()) { emailErr.setText("Поле обязательно для заполнения"); ok = false; }
        else if (at <= 0 || at == email.length() - 1 || email.indexOf('@', at + 1) != -1) {
            emailErr.setText("Нужен символ @ с текстом до и после"); ok = false;
        } else emailErr.setText(" ");

        String fn = firstNameField.getText().trim();
        if (fn.isEmpty()) { firstErr.setText("Поле обязательно для заполнения"); ok = false; }
        else if (!fn.matches("[\p{L}]+")) { firstErr.setText("Допускаются только буквы"); ok = false; }
        else firstErr.setText(" ");

        String ln = lastNameField.getText().trim();
        if (ln.isEmpty()) { lastErr.setText("Поле обязательно для заполнения"); ok = false; }
        else if (!ln.matches("[\p{L}]+")) { lastErr.setText("Допускаются только буквы"); ok = false; }
        else lastErr.setText(" ");

        String pt = patronymicField.getText().trim();
        if (!pt.isEmpty() && !pt.matches("[\p{L}]+")) { patrErr.setText("Допускаются только буквы"); ok = false; }
        else patrErr.setText(" ");

        String pass = new String(passwordField.getPassword());
        if (pass.isEmpty()) { passErr.setText("Поле обязательно для заполнения"); ok = false; }
        else if (pass.matches(".*[А-Яа-яЁё].*")) { passErr.setText("Русские буквы запрещены"); ok = false; }
        else if (pass.length() < 8) { passErr.setText("Минимум 8 символов"); ok = false; }
        else if (!pass.matches(".*[A-Z].*") || !pass.matches(".*[a-z].*") || !pass.matches(".*\d.*")) {
            passErr.setText("Нужны заглавная, строчная буква и цифра"); ok = false;
        } else passErr.setText(" ");

        submitBtn.setEnabled(ok);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RegistrationApp().setVisible(true));
    }
}
