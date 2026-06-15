import com.formdev.flatlaf.FlatDarkLaf;
import ui.LoginFrame;
import javax.swing.*;

public class FitTrackProApp {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new FlatDarkLaf());
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}