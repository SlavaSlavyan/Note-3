import javax.swing.*;
import java.awt.*;

public class MiniPaintFrame extends JFrame {
    private final PaintCanvas canvas = new PaintCanvas();
    private final JLabel sizeLabel = new JLabel("4");

    public MiniPaintFrame() {
        super("Mini Paint");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(820, 620);
        setLayout(new BorderLayout());

        JPanel toolbar = new JPanel();
        toolbar.setLayout(new BoxLayout(toolbar, BoxLayout.Y_AXIS));
        toolbar.setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));

        // Строка 1: размер кисти
        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 2));
        JButton minusBtn = new JButton("−");
        JButton plusBtn = new JButton("+");
        sizeLabel.setFont(new Font("Arial", Font.BOLD, 14));
        minusBtn.addActionListener(e -> {
            canvas.setBrushSize(canvas.getBrushSize() - 1);
            sizeLabel.setText(String.valueOf(canvas.getBrushSize()));
        });
        plusBtn.addActionListener(e -> {
            canvas.setBrushSize(canvas.getBrushSize() + 1);
            sizeLabel.setText(String.valueOf(canvas.getBrushSize()));
        });
        row1.add(new JLabel("Кисть:"));
        row1.add(minusBtn);
        row1.add(sizeLabel);
        row1.add(plusBtn);

        // Строка 2: палитра из 10 цветов + JColorChooser
        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 2));
        row2.add(new JLabel("Цвет:"));
        Color[] palette = {
            Color.BLACK, Color.DARK_GRAY, Color.GRAY, Color.RED, Color.ORANGE,
            Color.YELLOW, Color.GREEN, Color.BLUE, new Color(128, 0, 128), Color.PINK
        };
        for (Color c : palette) {
            JButton cb = new JButton();
            cb.setPreferredSize(new Dimension(26, 26));
            cb.setBackground(c);
            cb.setOpaque(true);
            cb.addActionListener(e -> canvas.setCurrentColor(c));
            row2.add(cb);
        }
        JButton customColor = new JButton("...");
        customColor.addActionListener(e -> {
            Color chosen = JColorChooser.showDialog(this, "Выберите цвет", Color.BLACK);
            if (chosen != null) canvas.setCurrentColor(chosen);
        });
        row2.add(customColor);

        // Строка 3: выбор фигуры + очистить
        JPanel row3 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));
        JComboBox<ToolType> toolBox = new JComboBox<>(ToolType.values());
        toolBox.addActionListener(e -> canvas.setCurrentTool((ToolType) toolBox.getSelectedItem()));
        JButton clearBtn = new JButton("Очистить");
        clearBtn.addActionListener(e -> canvas.clear());
        row3.add(new JLabel("Фигура:"));
        row3.add(toolBox);
        row3.add(clearBtn);

        toolbar.add(row1);
        toolbar.add(row2);
        toolbar.add(row3);

        add(toolbar, BorderLayout.NORTH);
        add(canvas, BorderLayout.CENTER);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MiniPaintFrame().setVisible(true));
    }
}
