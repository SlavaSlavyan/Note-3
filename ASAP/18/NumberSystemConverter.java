import javax.swing.*;
import java.awt.*;
import java.math.BigInteger;
import java.util.LinkedHashMap;
import java.util.Map;

public class NumberSystemConverter extends JFrame {
    private static final String[] BASES = {
        "Двоичная (2)", "Восьмеричная (8)", "Десятичная (10)", "Шестнадцатеричная (16)"
    };
    private static final int[] BASE_VALUES = {2, 8, 10, 16};

    private final JComboBox<String> fromBox = new JComboBox<>(BASES);
    private final JComboBox<String> toBox = new JComboBox<>(BASES);
    private final JLabel inputLabel = new JLabel("0", SwingConstants.RIGHT);
    private final JLabel outputLabel = new JLabel("0", SwingConstants.RIGHT);
    private final Map<String, JButton> digitButtons = new LinkedHashMap<>();
    private String inputStr = "0";

    public NumberSystemConverter() {
        super("Перевод систем счисления");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(360, 480);
        setLayout(new BorderLayout(10, 10));

        fromBox.setSelectedIndex(2); // Десятичная
        toBox.setSelectedIndex(0);   // Двоичная

        JPanel top = new JPanel(new GridLayout(4, 1, 5, 5));
        top.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));

        JPanel r1 = new JPanel(new BorderLayout(5, 0));
        r1.add(new JLabel("Из системы: "), BorderLayout.WEST);
        r1.add(fromBox, BorderLayout.CENTER);

        JPanel r2 = new JPanel(new BorderLayout(5, 0));
        r2.add(new JLabel("В систему:  "), BorderLayout.WEST);
        r2.add(toBox, BorderLayout.CENTER);

        inputLabel.setFont(new Font("Monospaced", Font.BOLD, 22));
        inputLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        outputLabel.setFont(new Font("Monospaced", Font.BOLD, 22));
        outputLabel.setForeground(new Color(0, 90, 160));
        outputLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        top.add(r1);
        top.add(inputLabel);
        top.add(r2);
        top.add(outputLabel);

        JPanel pad = new JPanel(new GridLayout(6, 3, 5, 5));
        pad.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
        String[] keys = {
            "A", "B", "C",
            "D", "E", "F",
            "7", "8", "9",
            "4", "5", "6",
            "1", "2", "3",
            "CLR", "←", "0"
        };
        for (String key : keys) {
            JButton btn = new JButton(key.equals("CLR") ? "C" : key);
            btn.setFont(new Font("Arial", Font.BOLD, 16));
            btn.addActionListener(e -> onKey(key));
            pad.add(btn);
            if (!key.equals("CLR") && !key.equals("←")) {
                digitButtons.put(key, btn);
            }
        }

        fromBox.addActionListener(e -> {
            inputStr = "0";
            inputLabel.setText(inputStr);
            updateButtonsEnabled();
            convert();
        });
        toBox.addActionListener(e -> convert());

        add(top, BorderLayout.NORTH);
        add(pad, BorderLayout.CENTER);
        updateButtonsEnabled();
        convert();
        setLocationRelativeTo(null);
    }

    private int getFromBase() { return BASE_VALUES[fromBox.getSelectedIndex()]; }
    private int getToBase() { return BASE_VALUES[toBox.getSelectedIndex()]; }

    private void updateButtonsEnabled() {
        int base = getFromBase();
        for (Map.Entry<String, JButton> e : digitButtons.entrySet()) {
            int val = Character.digit(e.getKey().charAt(0), 16);
            e.getValue().setEnabled(val < base);
        }
    }

    private void onKey(String key) {
        if (key.equals("CLR")) {
            inputStr = "0";
        } else if (key.equals("←")) {
            inputStr = inputStr.length() > 1 ? inputStr.substring(0, inputStr.length() - 1) : "0";
        } else {
            inputStr = inputStr.equals("0") ? key : inputStr + key;
        }
        inputLabel.setText(inputStr);
        convert();
    }

    private void convert() {
        try {
            BigInteger num = new BigInteger(inputStr, getFromBase());
            outputLabel.setText(num.toString(getToBase()).toUpperCase());
        } catch (Exception ex) {
            outputLabel.setText("Ошибка");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new NumberSystemConverter().setVisible(true));
    }
}
