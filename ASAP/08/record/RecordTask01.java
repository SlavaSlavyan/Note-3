public class RecordTask01 {
    record Point(int x, int y) {}

    public static void main(String[] args) {
        Point p1 = new Point(3, 5);
        Point p2 = new Point(4, 9);
        System.out.println("Точка 1: " + p1);
        System.out.println("Точка 2: " + p2);
        System.out.println("X1 = " + p1.x() + ", X2 = " + p2.x());
        System.out.println("Y1 = " + p1.y() + ", Y2 = " + p2.y());
    }
}
