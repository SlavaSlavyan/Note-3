/** Выбрасывается, когда поток ввода закончился (например, Ctrl+D / Ctrl+Z). */
public class InputClosedException extends RuntimeException {
    public InputClosedException() {
        super("Ввод завершён.");
    }
}
