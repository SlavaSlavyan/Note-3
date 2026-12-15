import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

public class PaintCanvas extends JPanel {
    private final List<DrawableShape> shapes = new ArrayList<>();
    private DrawableShape currentShape;
    private ToolType currentTool = ToolType.PENCIL;
    private Color currentColor = Color.BLACK;
    private int brushSize = 4;

    public PaintCanvas() {
        setBackground(Color.WHITE);
        MouseAdapter ma = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                currentShape = new DrawableShape(currentTool, currentColor, brushSize, e.getPoint());
                repaint();
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                if (currentShape == null) return;
                if (currentTool == ToolType.PENCIL || currentTool == ToolType.ERASER) {
                    currentShape.addPoint(e.getPoint());
                } else {
                    currentShape.setEnd(e.getPoint());
                }
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (currentShape != null) {
                    shapes.add(currentShape);
                    currentShape = null;
                    repaint();
                }
            }
        };
        addMouseListener(ma);
        addMouseMotionListener(ma);
    }

    public void setCurrentTool(ToolType tool) { this.currentTool = tool; }
    public void setCurrentColor(Color color) { this.currentColor = color; }
    public void setBrushSize(int size) { this.brushSize = Math.max(1, Math.min(50, size)); }
    public int getBrushSize() { return brushSize; }

    public void clear() {
        shapes.clear();
        currentShape = null;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        for (DrawableShape s : shapes) s.draw(g2);
        if (currentShape != null) currentShape.draw(g2);
    }
}
