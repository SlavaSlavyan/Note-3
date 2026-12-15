import javax.swing.*;
import java.awt.*;

public class Task09ClickerGridBag {
    private static int value = 0;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Моско");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(500, 500);
            frame.setLayout(new GridBagLayout());

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.fill = GridBagConstraints.BOTH;
            gbc.insets = new Insets(10, 10, 10, 10);

            JLabel counter = new JLabel("Число: 0", SwingConstants.CENTER);
            counter.setFont(new Font("Arial", Font.BOLD, 28));
            gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 3; gbc.weightx = 1.0; gbc.weighty = 0.2;
            frame.add(counter, gbc);

            JButton b1 = new JButton("+1");
            JButton b2 = new JButton("+2");
            JButton b3 = new JButton("+5");
            JButton b4 = new JButton("+10");
            JButton[] btns = {b1, b2, b3, b4};
            int[] steps = {1, 2, 5, 10};
            for (int i = 0; i < 4; i++) {
                int step = steps[i];
                btns[i].setFont(new Font("Arial", Font.BOLD, 24));
                btns[i].addActionListener(e -> {
                    value += step;
                    counter.setText("Число: " + value);
                });
            }

            // Строка 1: широкая 1 (2 колонки) + узкая 2 (1 колонка)
            gbc.gridy = 1; gbc.weighty = 0.4;
            gbc.gridx = 0; gbc.gridwidth = 2; gbc.weightx = 0.7;
            frame.add(b1, gbc);
            gbc.gridx = 2; gbc.gridwidth = 1; gbc.weightx = 0.3;
            frame.add(b2, gbc);

            // Строка 2: узкая 3 (1 колонка) + широкая 4 (2 колонки)
            gbc.gridy = 2; gbc.weighty = 0.4;
            gbc.gridx = 0; gbc.gridwidth = 1; gbc.weightx = 0.3;
            frame.add(b3, gbc);
            gbc.gridx = 1; gbc.gridwidth = 2; gbc.weightx = 0.7;
            frame.add(b4, gbc);

            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
