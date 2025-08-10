package lab3;
import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BanditModel model = new BanditModel();
            new BanditGUI(model);
        });
    }
}