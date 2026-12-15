public enum ToolType {
    PENCIL("Карандаш"),
    RECTANGLE("Прямоугольник"),
    OVAL("Овал"),
    ERASER("Ластик");

    private final String label;
    ToolType(String label) { this.label = label; }
    @Override public String toString() { return label; }
}
