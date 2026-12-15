import javax.swing.*;
import java.awt.*;

public class Task10ClickerBorder {
    private static int value = 0;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Моско");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(500, 500);
            frame.setLayout(new BorderLayout(10, 10));

            JLabel counter = new JLabel("Число: 0", SwingConstants.CENTER);
            counter.setFont(new Font("Arial", Font.BOLD, 28));

            JButton b1 = new JButton("+1");
            JButton b2 = new JButton("+2");
            JButton b3 = new JButton("+5");
            JButton b4 = new JButton("+10");

            b1.setPreferredSize(new Dimension(110, 100));
            b2.setPreferredSize(new Dimension(100, 90));
            b3.setPreferredSize(new Dimension(110, 100));
            b4.setPreferredSize(new Dimension(100, 90));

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

            frame.add(b2, BorderLayout.NORTH);
            frame.add(b1, BorderLayout.WEST);
            frame.add(counter, BorderLayout.CENTER);
            frame.add(b3, BorderLayout.EAST);
            frame.add(b4, BorderLayout.SOUTH);

            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
