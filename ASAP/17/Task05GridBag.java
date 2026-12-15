import javax.swing.*;
import java.awt.*;

public class Task05GridBag {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Моско");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new GridBagLayout());
            frame.setSize(380, 200);

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(8, 8, 8, 8);

            JLabel label = new JLabel("Введите ваше имя:");
            label.setPreferredSize(new Dimension(130, 28));
            gbc.gridx = 0; gbc.gridy = 0;
            frame.add(label, gbc);

            JTextField field = new JTextField();
            field.setPreferredSize(new Dimension(170, 28));
            gbc.gridx = 1; gbc.gridy = 0;
            frame.add(field, gbc);

            JButton btn = new JButton("Приветствовать", UIManager.getIcon("OptionPane.informationIcon"));
            btn.setPreferredSize(new Dimension(220, 45));
            gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
            frame.add(btn, gbc);

            btn.addActionListener(e -> {
                String name = field.getText().trim();
                if (name.isEmpty()) name = "Гость";
                JFrame greet = new JFrame("Приветствие");
                greet.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                greet.setLayout(new GridBagLayout());
                greet.setSize(300, 140);
                JLabel msg = new JLabel("Привет, " + name + "!");
                msg.setFont(new Font("Arial", Font.BOLD, 16));
                greet.add(msg);
                greet.setLocation(frame.getX() + frame.getWidth() + 10, frame.getY());
                greet.setVisible(true);
            });

            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
