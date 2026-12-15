import javax.swing.*;
import java.awt.*;

public class Task04Box {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Моско");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            JPanel panel = new JPanel();
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

            JLabel label = new JLabel("Введите ваше имя:");
            label.setPreferredSize(new Dimension(200, 25));
            label.setAlignmentX(Component.CENTER_ALIGNMENT);

            JTextField field = new JTextField();
            field.setMaximumSize(new Dimension(260, 32));
            field.setPreferredSize(new Dimension(260, 32));
            field.setAlignmentX(Component.CENTER_ALIGNMENT);

            JButton btn = new JButton("Приветствовать", UIManager.getIcon("OptionPane.informationIcon"));
            btn.setMaximumSize(new Dimension(220, 45));
            btn.setPreferredSize(new Dimension(220, 45));
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);

            btn.addActionListener(e -> {
                String name = field.getText().trim();
                if (name.isEmpty()) name = "Гость";
                JFrame greet = new JFrame("Приветствие");
                greet.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                JPanel gp = new JPanel();
                gp.setLayout(new BoxLayout(gp, BoxLayout.Y_AXIS));
                gp.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));
                JLabel msg = new JLabel("Привет, " + name + "!");
                msg.setFont(new Font("Arial", Font.BOLD, 16));
                msg.setAlignmentX(Component.CENTER_ALIGNMENT);
                gp.add(msg);
                greet.setContentPane(gp);
                greet.setSize(300, 140);
                greet.setLocation(frame.getX() + frame.getWidth() + 10, frame.getY());
                greet.setVisible(true);
            });

            panel.add(label);
            panel.add(Box.createVerticalStrut(10));
            panel.add(field);
            panel.add(Box.createVerticalStrut(15));
            panel.add(btn);

            frame.setContentPane(panel);
            frame.setSize(360, 200);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
