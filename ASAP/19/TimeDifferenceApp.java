import javax.swing.*;
import java.awt.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;

public class TimeDifferenceApp extends JFrame {
    private static final String MODE_DATE = "Только дата (дд.мм.гггг)";
    private static final String MODE_DATETIME = "Дата + время (дд.мм.гггг чч:мм)";
    private static final String MODE_TIME = "Только время (чч:мм)";

    private final JComboBox<String> modeBox = new JComboBox<>(new String[]{MODE_DATE, MODE_DATETIME, MODE_TIME});
    private final JLabel fromLbl = new JLabel("От (дата):");
    private final JLabel toLbl = new JLabel("До (дата):");
    private final JTextField fromField = new JTextField("01.01.2025");
    private final JTextField toField = new JTextField("01.01.2026");
    private final JLabel hintLabel = new JLabel("Пример: 01.01.2025");
    private final JTextArea resultArea = new JTextArea(8, 30);

    public TimeDifferenceApp() {
        super("Подсчёт разницы времени");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(440, 380);
        setLayout(new BorderLayout(10, 10));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(10, 12, 5, 12));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 5, 5, 5);
        g.fill = GridBagConstraints.HORIZONTAL;

        g.gridx = 0; g.gridy = 0; g.weightx = 0.3; form.add(new JLabel("Режим:"), g);
        g.gridx = 1; g.weightx = 0.7; form.add(modeBox, g);

        g.gridx = 0; g.gridy = 1; g.weightx = 0.3; form.add(fromLbl, g);
        g.gridx = 1; g.weightx = 0.7; form.add(fromField, g);

        g.gridx = 0; g.gridy = 2; g.weightx = 0.3; form.add(toLbl, g);
        g.gridx = 1; g.weightx = 0.7; form.add(toField, g);

        JButton calcBtn = new JButton("Рассчитать разницу");
        g.gridx = 0; g.gridy = 3; g.gridwidth = 2; form.add(calcBtn, g);

        hintLabel.setForeground(Color.DARK_GRAY);
        g.gridy = 4; form.add(hintLabel, g);

        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        modeBox.addActionListener(e -> updateMode());
        calcBtn.addActionListener(e -> calculate());

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(resultArea), BorderLayout.CENTER);
        setLocationRelativeTo(null);
    }

    private void updateMode() {
        String mode = (String) modeBox.getSelectedItem();
        if (MODE_DATE.equals(mode)) {
            fromLbl.setText("От (дата):");
            toLbl.setText("До (дата):");
            hintLabel.setText("Пример: 01.01.2025");
        } else if (MODE_DATETIME.equals(mode)) {
            fromLbl.setText("От (дата+время):");
            toLbl.setText("До (дата+время):");
            hintLabel.setText("Пример: 01.01.2025 14:30");
        } else {
            fromLbl.setText("От (время):");
            toLbl.setText("До (время):");
            hintLabel.setText("Пример: 09:00 (если «до» меньше «от» — через полночь)");
        }
        fromField.setText("");
        toField.setText("");
        resultArea.setText("");
    }

    private void calculate() {
        String s1 = fromField.getText().trim();
        String s2 = toField.getText().trim();
        if (s1.isEmpty() || s2.isEmpty()) {
            resultArea.setText("Ошибка: Заполните оба поля.");
            return;
        }
        String mode = (String) modeBox.getSelectedItem();
        try {
            if (MODE_DATE.equals(mode)) {
                DateTimeFormatter f = DateTimeFormatter.ofPattern("dd.MM.yyyy");
                LocalDate d1 = LocalDate.parse(s1, f);
                LocalDate d2 = LocalDate.parse(s2, f);
                if (d2.isBefore(d1)) { LocalDate t = d1; d1 = d2; d2 = t; }
                long days = ChronoUnit.DAYS.between(d1, d2);
                Period p = Period.between(d1, d2);
                resultArea.setText(String.format(
                    "Режим: только дата%nОт: %s%nДо: %s%nВсего дней: %d%nНедель: %d (остаток %d дн.)%nЭто %d г. %d мес. %d дн.",
                    d1.format(f), d2.format(f), days, days / 7, days % 7, p.getYears(), p.getMonths(), p.getDays()
                ));
            } else if (MODE_DATETIME.equals(mode)) {
                DateTimeFormatter f = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
                LocalDateTime dt1 = LocalDateTime.parse(s1, f);
                LocalDateTime dt2 = LocalDateTime.parse(s2, f);
                if (dt2.isBefore(dt1)) { LocalDateTime t = dt1; dt1 = dt2; dt2 = t; }
                Duration dur = Duration.between(dt1, dt2);
                long days = dur.toDays();
                long hrs = dur.toHoursPart();
                long mins = dur.toMinutesPart();
                long secs = dur.toSecondsPart();
                Period p = Period.between(dt1.toLocalDate(), dt2.toLocalDate());
                resultArea.setText(String.format(
                    "Режим: дата + время%nОт: %s%nДо: %s%nВсего: %d дн. %02d:%02d:%02d%nВсего часов: %d%nВсего минут: %d%nВсего секунд: %d%nКалендарно: %d г. %d мес. %d дн.",
                    dt1.format(f), dt2.format(f), days, hrs, mins, secs, dur.toHours(), dur.toMinutes(), dur.getSeconds(),
                    p.getYears(), p.getMonths(), p.getDays()
                ));
            } else {
                DateTimeFormatter f = DateTimeFormatter.ofPattern("HH:mm");
                LocalTime t1 = LocalTime.parse(s1, f);
                LocalTime t2 = LocalTime.parse(s2, f);
                Duration dur = Duration.between(t1, t2);
                if (dur.isNegative()) dur = dur.plusHours(24);
                resultArea.setText(String.format(
                    "Режим: только время%nОт: %s%nДо: %s%nРазница: %02d:%02d:%02d%nВсего часов: %d%nВсего минут: %d%nВсего секунд: %d",
                    t1.format(f), t2.format(f), dur.toHours(), dur.toMinutesPart(), dur.toSecondsPart(),
                    dur.toHours(), dur.toMinutes(), dur.getSeconds()
                ));
            }
        } catch (DateTimeParseException ex) {
            resultArea.setText("Ошибка: Неверный формат ввода. " + hintLabel.getText());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TimeDifferenceApp().setVisible(true));
    }
}
