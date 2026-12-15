import javax.swing.*;
import java.awt.*;

public class Task02Border {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Моско");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout(10, 10));
            frame.setSize(380, 180);

            JLabel label = new JLabel("Введите ваше имя:", SwingConstants.CENTER);
            label.setPreferredSize(new Dimension(360, 30));

            JTextField field = new JTextField();
            field.setPreferredSize(new Dimension(250, 35));

            JButton btn = new JButton("Приветствовать", UIManager.getIcon("OptionPane.informationIcon"));
            btn.setPreferredSize(new Dimension(220, 45));

            btn.addActionListener(e -> {
                String name = field.getText().trim();
                if (name.isEmpty()) name = "Гость";
                JFrame greet = new JFrame("Приветствие");
                greet.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                greet.setLayout(new BorderLayout());
                greet.setSize(300, 140);
                JLabel msg = new JLabel("Привет, " + name + "!", SwingConstants.CENTER);
                msg.setPreferredSize(new Dimension(260, 50));
                msg.setFont(new Font("Arial", Font.BOLD, 16));
                greet.add(msg, BorderLayout.CENTER);
                greet.setLocation(frame.getX() + frame.getWidth() + 10, frame.getY());
                greet.setVisible(true);
            });

            frame.add(label, BorderLayout.NORTH);
            frame.add(field, BorderLayout.CENTER);
            frame.add(btn, BorderLayout.SOUTH);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
