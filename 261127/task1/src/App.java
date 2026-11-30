import javax.swing.*;
import java.awt.*;

public class App {
    public static void main(String[] args) {
        // размер 400x300, заголовок с фамилией
        JFrame frame = new JFrame("Задание 1 и Фамилия");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // текст, который нельзя менять
        JLabel label = new JLabel("Этот текст нельзя изменить");
        label.setHorizontalAlignment(SwingConstants.LEFT);
        label.setVerticalAlignment(SwingConstants.TOP);

        // слева сверху
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(label, BorderLayout.NORTH);

        frame.add(panel, BorderLayout.WEST);
        frame.setVisible(true);
    }
}