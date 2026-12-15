import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class CurrencyConverter extends JFrame {
    private static final String[] CURRENCIES = {"RUB", "USD", "EUR", "CNY", "GBP"};
    private final Map<String, Map<String, Double>> rates = new HashMap<>();

    private final JComboBox<String> fromBox = new JComboBox<>(CURRENCIES);
    private final JComboBox<String> toBox = new JComboBox<>(CURRENCIES);
    private final JLabel inputLabel = new JLabel("0", SwingConstants.RIGHT);
    private final JLabel outputLabel = new JLabel("0.00", SwingConstants.RIGHT);
    private String inputStr = "0";

    public CurrencyConverter() {
        super("Конвертер валют");
        initRates();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(340, 440);
        setLayout(new BorderLayout(10, 10));

        toBox.setSelectedItem("USD");

        JPanel top = new JPanel(new GridLayout(4, 1, 5, 5));
        top.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));

        JPanel fromRow = new JPanel(new BorderLayout(5, 0));
        fromRow.add(new JLabel("Из: "), BorderLayout.WEST);
        fromRow.add(fromBox, BorderLayout.CENTER);

        JPanel toRow = new JPanel(new BorderLayout(5, 0));
        toRow.add(new JLabel("В:  "), BorderLayout.WEST);
        toRow.add(toBox, BorderLayout.CENTER);

        inputLabel.setFont(new Font("Arial", Font.BOLD, 24));
        inputLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        outputLabel.setFont(new Font("Arial", Font.BOLD, 24));
        outputLabel.setForeground(new Color(0, 100, 0));
        outputLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        top.add(fromRow);
        top.add(inputLabel);
        top.add(toRow);
        top.add(outputLabel);

        fromBox.addActionListener(e -> convert());
        toBox.addActionListener(e -> convert());

        JPanel pad = new JPanel(new GridLayout(4, 3, 6, 6));
        pad.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
        String[] keys = {"7", "8", "9", "4", "5", "6", "1", "2", "3", ".", "0", "C"};
        for (String key : keys) {
            JButton btn = new JButton(key);
            btn.setFont(new Font("Arial", Font.BOLD, 20));
            btn.addActionListener(e -> onKey(key));
            pad.add(btn);
        }

        add(top, BorderLayout.NORTH);
        add(pad, BorderLayout.CENTER);
        setLocationRelativeTo(null);
        convert();
    }

    private void initRates() {
        rates.put("CNY", Map.of("CNY", 1.0, "RUB", 12.43, "USD", 0.15, "EUR", 0.14, "GBP", 0.12));
        rates.put("USD", Map.of("USD", 1.0, "RUB", 83.04, "CNY", 6.66, "EUR", 0.92, "GBP", 0.77));
        rates.put("EUR", Map.of("EUR", 1.0, "RUB", 90.57, "USD", 1.08, "CNY", 7.21, "GBP", 0.83));
        rates.put("GBP", Map.of("GBP", 1.0, "RUB", 108.19, "USD", 1.30, "EUR", 1.20, "CNY", 8.64));
        rates.put("RUB", Map.of("RUB", 1.0, "CNY", 0.08, "USD", 0.01, "EUR", 0.01, "GBP", 0.01));
    }

    private void onKey(String key) {
        if (key.equals("C")) {
            inputStr = "0";
        } else if (key.equals(".")) {
            if (!inputStr.contains(".")) inputStr += ".";
        } else {
            if (inputStr.equals("0")) inputStr = key;
            else inputStr += key;
        }
        inputLabel.setText(inputStr);
        convert();
    }

    private void convert() {
        try {
            double val = Double.parseDouble(inputStr);
            String from = (String) fromBox.getSelectedItem();
            String to = (String) toBox.getSelectedItem();
            double rate = rates.get(from).get(to);
            outputLabel.setText(String.format(Locale.US, "%.2f", val * rate));
        } catch (NumberFormatException ex) {
            outputLabel.setText("0.00");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CurrencyConverter().setVisible(true));
    }
}
