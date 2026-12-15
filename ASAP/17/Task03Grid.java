import javax.swing.*;
import java.awt.*;

public class Task03Grid {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Моско");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new GridLayout(3, 1, 10, 10));
            frame.setSize(360, 200);

            JLabel label = new JLabel("Введите ваше имя:", SwingConstants.CENTER);
            label.setPreferredSize(new Dimension(300, 35));

            JTextField field = new JTextField();
            field.setPreferredSize(new Dimension(300, 35));

            JButton btn = new JButton("Приветствовать", UIManager.getIcon("OptionPane.informationIcon"));
            btn.setPreferredSize(new Dimension(300, 45));

            btn.addActionListener(e -> {
                String name = field.getText().trim();
                if (name.isEmpty()) name = "Гость";
                JFrame greet = new JFrame("Приветствие");
                greet.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                greet.setLayout(new GridLayout(1, 1));
                greet.setSize(300, 140);
                JLabel msg = new JLabel("Привет, " + name + "!", SwingConstants.CENTER);
                msg.setPreferredSize(new Dimension(260, 50));
                msg.setFont(new Font("Arial", Font.BOLD, 16));
                greet.add(msg);
                greet.setLocation(frame.getX() + frame.getWidth() + 10, frame.getY());
                greet.setVisible(true);
            });

            frame.add(label);
            frame.add(field);
            frame.add(btn);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
