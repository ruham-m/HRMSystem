package hrm;

import hrm.db.DatabaseManager;
import hrm.ui.MainFrame;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        // Look and feel — try Nimbus first, fall back to System.
        try {
            for (UIManager.LookAndFeelInfo lf : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(lf.getName())) {
                    UIManager.setLookAndFeel(lf.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
            catch (Exception e2) { /* keep default */ }
        }

        DatabaseManager.init();

        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
