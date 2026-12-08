import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args) {
        Game.reloadGame();
        SwingUtilities.invokeLater(() -> {
            new GUI().setVisible(true);
        });
    } 
}

