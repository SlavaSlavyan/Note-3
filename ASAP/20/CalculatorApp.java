import javax.swing.*;
import java.awt.*;
import java.util.LinkedList;

public class CalculatorApp extends JFrame {
    private final JLabel display = new JLabel("0", SwingConstants.RIGHT);
    private final JTextArea historyArea = new JTextArea();
    private final LinkedList<String> history = new LinkedList<>();

    private double firstOperand = 0;
    private String pendingOp = null;
    private boolean startNewNumber = true;

    public CalculatorApp() {
        super("Калькулятор");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(580, 420);
        setLayout(new BorderLayout(10, 10));

        display.setFont(new Font("Arial", Font.BOLD, 30));
        display.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(8, 10, 4, 10),
            BorderFactory.createLineBorder(Color.GRAY)
        ));
        add(display, BorderLayout.NORTH);

        JPanel left = new JPanel(new BorderLayout(6, 6));
        left.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 0));

        JPanel grid = new JPanel(new GridLayout(5, 4, 6, 6));
        String[] buttons = {
            "C", "←", "%", "√",
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+"
        };
        for (String text : buttons) {
            JButton b = new JButton(text);
            b.setFont(new Font("Arial", Font.BOLD, 18));
            b.addActionListener(e -> handleButton(text));
            grid.add(b);
        }

        JButton powBtn = new JButton("x^y (возвести в степень)");
        powBtn.setFont(new Font("Arial", Font.BOLD, 14));
        powBtn.addActionListener(e -> handleButton("^"));

        left.add(grid, BorderLayout.CENTER);
        left.add(powBtn, BorderLayout.SOUTH);

        JPanel right = new JPanel(new BorderLayout(6, 6));
        right.setBorder(BorderFactory.createTitledBorder("История (последние 10)"));
        right.setPreferredSize(new Dimension(210, 0));
        historyArea.setEditable(false);
        historyArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JButton clearHist = new JButton("Стереть историю");
        clearHist.addActionListener(e -> {
            history.clear();
            historyArea.setText("");
        });
        right.add(new JScrollPane(historyArea), BorderLayout.CENTER);
        right.add(clearHist, BorderLayout.SOUTH);

        add(left, BorderLayout.CENTER);
        add(right, BorderLayout.EAST);
        setLocationRelativeTo(null);
    }

    private void addHistory(String entry) {
        history.addLast(entry);
        if (history.size() > 10) history.removeFirst();
        historyArea.setText(String.join("\n", history));
    }

    private String fmt(double v) {
        return v == (long) v ? String.valueOf((long) v) : String.format("%.6f", v).replaceAll("0+$", "").replaceAll("\.$", "");
    }

    private void handleButton(String cmd) {
        String cur = display.getText();
        switch (cmd) {
            case "C" -> {
                display.setText("0");
                firstOperand = 0;
                pendingOp = null;
                startNewNumber = true;
            }
            case "←" -> {
                if (!startNewNumber && cur.length() > 1) display.setText(cur.substring(0, cur.length() - 1));
                else { display.setText("0"); startNewNumber = true; }
            }
            case "√" -> {
                double val = Double.parseDouble(cur);
                if (val < 0) { display.setText("Ошибка"); startNewNumber = true; return; }
                double res = Math.sqrt(val);
                addHistory("√" + fmt(val) + " = " + fmt(res));
                display.setText(fmt(res));
                startNewNumber = true;
            }
            case "%" -> {
                double val = Double.parseDouble(cur);
                double res = val / 100.0;
                addHistory(fmt(val) + "% = " + fmt(res));
                display.setText(fmt(res));
                startNewNumber = true;
            }
            case "+", "-", "*", "/", "^" -> {
                firstOperand = Double.parseDouble(cur);
                pendingOp = cmd;
                startNewNumber = true;
            }
            case "=" -> {
                if (pendingOp == null) return;
                double second = Double.parseDouble(cur);
                double res;
                switch (pendingOp) {
                    case "+" -> res = firstOperand + second;
                    case "-" -> res = firstOperand - second;
                    case "*" -> res = firstOperand * second;
                    case "/" -> {
                        if (second == 0) { display.setText("Деление на 0"); pendingOp = null; startNewNumber = true; return; }
                        res = firstOperand / second;
                    }
                    case "^" -> res = Math.pow(firstOperand, second);
                    default -> { return; }
                }
                addHistory(fmt(firstOperand) + " " + pendingOp + " " + fmt(second) + " = " + fmt(res));
                display.setText(fmt(res));
                pendingOp = null;
                startNewNumber = true;
            }
            case "." -> {
                if (startNewNumber) { display.setText("0."); startNewNumber = false; }
                else if (!cur.contains(".")) display.setText(cur + ".");
            }
            default -> { // digits
                if (startNewNumber || cur.equals("0")) { display.setText(cmd); startNewNumber = false; }
                else display.setText(cur + cmd);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculatorApp().setVisible(true));
    }
}
