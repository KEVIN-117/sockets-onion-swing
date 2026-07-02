package bootstrap;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.plaf.nimbus.NimbusLookAndFeel;

import config.ThemeManager;
import config.theme.DarkTheme;
import config.theme.LightTheme;
import ui.atoms.Button;

public class MainServer {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Server Socket");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
            frame.setLocationRelativeTo(null);

            try {
                UIManager.setLookAndFeel(new NimbusLookAndFeel());
            } catch (Exception e) {
                e.printStackTrace();
            }

            ThemeManager manager = ThemeManager.getInstance();
            manager.setTheme(new DarkTheme());

            ui.pages.AdminLoginPage mainPage = new ui.pages.AdminLoginPage();

            Button themeToggleBtn = new Button("Toggle Theme");
            themeToggleBtn.addActionListener(e -> {
                if (manager.getCurrentTheme() instanceof DarkTheme) {
                    manager.setTheme(new LightTheme());
                } else {
                    manager.setTheme(new DarkTheme());
                }
            });

            // Use a wrapper panel to hold both the login page and the toggle button
            JPanel wrapper = new JPanel(new java.awt.BorderLayout());
            wrapper.add(mainPage, java.awt.BorderLayout.CENTER);

            wrapper.add(themeToggleBtn, java.awt.BorderLayout.SOUTH);

            frame.add(wrapper);

            frame.setVisible(true);

        });
    }
}
