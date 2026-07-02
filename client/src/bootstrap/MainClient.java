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
import ui.pages.ClientLoginPage;

public class MainClient {
    public static void main(String[] args) {
        System.out.println("Starting client preview...");

        SwingUtilities.invokeLater(() -> {
            // 1. Configuramos el marco (Ventana)
            JFrame frame = new JFrame("Theme System Preview");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 300);
            frame.setLocationRelativeTo(null);
            try {
                UIManager.setLookAndFeel(new NimbusLookAndFeel());
            } catch (Exception e) {
                e.printStackTrace();
            }

            ThemeManager manager = ThemeManager.getInstance();
            manager.setTheme(new DarkTheme());

            ClientLoginPage mainPage = new ui.pages.ClientLoginPage();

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
