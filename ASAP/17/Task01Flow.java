import javax.swing.*;
import java.awt.*;

public class Task01Flow {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Моско");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 15));
            frame.setSize(360, 180);

            JLabel label = new JLabel("Введите ваше имя:");
            label.setPreferredSize(new Dimension(130, 30));

            JTextField field = new JTextField();
            field.setPreferredSize(new Dimension(170, 30));

            JButton btn = new JButton("Приветствовать", UIManager.getIcon("OptionPane.informationIcon"));
            btn.setPreferredSize(new Dimension(200, 45));

            btn.addActionListener(e -> {
                String name = field.getText().trim();
                if (name.isEmpty()) name = "Гость";
                JFrame greet = new JFrame("Приветствие");
                greet.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                greet.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 30));
                greet.setSize(300, 140);
                JLabel msg = new JLabel("Привет, " + name + "!", SwingConstants.CENTER);
                msg.setPreferredSize(new Dimension(260, 40));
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
