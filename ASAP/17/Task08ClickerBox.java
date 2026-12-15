import javax.swing.*;
import java.awt.*;

public class Task08ClickerBox {
    private static int value = 0;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Моско");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(500, 500);

            JPanel root = new JPanel();
            root.setLayout(new BoxLayout(root, BoxLayout.Y_AXIS));
            root.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

            JLabel counter = new JLabel("Число: 0");
            counter.setFont(new Font("Arial", Font.BOLD, 28));
            counter.setAlignmentX(Component.CENTER_ALIGNMENT);
            root.add(counter);
            root.add(Box.createVerticalStrut(20));

            JPanel row1 = new JPanel();
            row1.setLayout(new BoxLayout(row1, BoxLayout.X_AXIS));
            JPanel row2 = new JPanel();
            row2.setLayout(new BoxLayout(row2, BoxLayout.X_AXIS));

            int[] steps = {1, 2, 5, 10};
            for (int i = 0; i < 4; i++) {
                int step = steps[i];
                JButton b = new JButton("+" + step);
                b.setFont(new Font("Arial", Font.BOLD, 24));
                b.setMaximumSize(new Dimension(220, 150));
                b.addActionListener(e -> {
                    value += step;
                    counter.setText("Число: " + value);
                });
                if (i == 0) { row1.add(b); row1.add(Box.createHorizontalStrut(15)); }
                else if (i == 1) row1.add(b);
                else if (i == 2) { row2.add(b); row2.add(Box.createHorizontalStrut(15)); }
                else row2.add(b);
            }

            root.add(row1);
            root.add(Box.createVerticalStrut(15));
            root.add(row2);

            frame.setContentPane(root);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
