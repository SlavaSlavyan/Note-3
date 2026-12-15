import javax.swing.*;
import java.awt.*;

public class Task06ClickerFlow {
    private static int value = 0;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Моско");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(500, 500);
            frame.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));

            JLabel counter = new JLabel("Число: 0", SwingConstants.CENTER);
            counter.setPreferredSize(new Dimension(440, 70));
            counter.setFont(new Font("Arial", Font.BOLD, 28));
            frame.add(counter);

            int[] steps = {1, 2, 5, 10};
            for (int step : steps) {
                JButton b = new JButton("+" + step);
                b.setPreferredSize(new Dimension(200, 140));
                b.setFont(new Font("Arial", Font.BOLD, 24));
                b.addActionListener(e -> {
                    value += step;
                    counter.setText("Число: " + value);
                });
                frame.add(b);
            }

            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
