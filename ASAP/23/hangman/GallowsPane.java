import javax.swing.*;
import java.awt.*;

public class GallowsPane extends JPanel {
    private int errors = 0;

    public GallowsPane() {
        setPreferredSize(new Dimension(240, 240));
        setBackground(Color.WHITE);
    }

    public void setErrors(int errors) {
        this.errors = errors;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setStroke(new BasicStroke(3));
        g2.setColor(Color.BLACK);

        // Основа виселицы
        g2.drawLine(30, 210, 140, 210);
        g2.drawLine(65, 210, 65, 30);
        g2.drawLine(65, 30, 155, 30);
        g2.drawLine(155, 30, 155, 55);

        if (errors >= 1) g2.drawOval(138, 55, 34, 34);      // Голова
        if (errors >= 2) g2.drawLine(155, 89, 155, 145);    // Туловище
        if (errors >= 3) g2.drawLine(155, 100, 125, 128);   // Левая рука
        if (errors >= 4) g2.drawLine(155, 100, 185, 128);   // Правая рука
        if (errors >= 5) g2.drawLine(155, 145, 130, 185);   // Левая нога
        if (errors >= 6) g2.drawLine(155, 145, 180, 185);   // Правая нога
    }
}
