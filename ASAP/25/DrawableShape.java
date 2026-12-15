import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class DrawableShape {
    private final ToolType tool;
    private final Color color;
    private final int strokeSize;
    private final List<Point> points = new ArrayList<>();
    private Point start, end;

    public DrawableShape(ToolType tool, Color color, int strokeSize, Point start) {
        this.tool = tool;
        this.color = (tool == ToolType.ERASER) ? Color.WHITE : color;
        this.strokeSize = strokeSize;
        this.start = start;
        this.end = start;
        points.add(start);
    }

    public void addPoint(Point p) {
        points.add(p);
        this.end = p;
    }

    public void setEnd(Point p) {
        this.end = p;
    }

    public void draw(Graphics2D g2) {
        g2.setColor(color);
        g2.setStroke(new BasicStroke(strokeSize, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        if (tool == ToolType.PENCIL || tool == ToolType.ERASER) {
            for (int i = 1; i < points.size(); i++) {
                Point p1 = points.get(i - 1);
                Point p2 = points.get(i);
                g2.drawLine(p1.x, p1.y, p2.x, p2.y);
            }
        } else {
            int x = Math.min(start.x, end.x);
            int y = Math.min(start.y, end.y);
            int w = Math.abs(end.x - start.x);
            int h = Math.abs(end.y - start.y);
            if (tool == ToolType.RECTANGLE) g2.drawRect(x, y, w, h);
            else if (tool == ToolType.OVAL) g2.drawOval(x, y, w, h);
        }
    }
}
