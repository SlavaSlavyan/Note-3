import javax.swing.*;
import java.awt.*;

public class Task07ClickerGrid {
    private static int value = 0;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Моско");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(500, 500);
            frame.setLayout(new GridLayout(3, 1, 10, 10));

            JLabel counter = new JLabel("Число: 0", SwingConstants.CENTER);
            counter.setFont(new Font("Arial", Font.BOLD, 28));
            frame.add(counter);

            JPanel row1 = new JPanel(new GridLayout(1, 2, 10, 10));
            JPanel row2 = new JPanel(new GridLayout(1, 2, 10, 10));

            int[] steps = {1, 2, 5, 10};
            for (int i = 0; i < 4; i++) {
                int step = steps[i];
                JButton b = new JButton("+" + step);
                b.setFont(new Font("Arial", Font.BOLD, 24));
                b.addActionListener(e -> {
                    value += step;
                    counter.setText("Число: " + value);
                });
                if (i < 2) row1.add(b); else row2.add(b);
            }

            frame.add(row1);
            frame.add(row2);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
