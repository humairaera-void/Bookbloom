package bookbloom;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import bookbloom.ui.BookBloomFrame;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception exception) {
                // Keep Swing's default look and feel if the system theme is unavailable.
            }

            BookBloomFrame frame = new BookBloomFrame();
            frame.setVisible(true);
        });
    }
}
