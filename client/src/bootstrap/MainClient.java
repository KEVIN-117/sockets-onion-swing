package bootstrap;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.plaf.nimbus.NimbusLookAndFeel;

import config.ThemeManager;
import config.theme.DarkTheme;
import config.theme.LightTheme;
import ui.atoms.ThemedButton;
import ui.pages.ThemedPage;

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
            } catch (UnsupportedLookAndFeelException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

            // 2. Usamos nuestra ThemedPage como panel principal
            ThemedPage mainPage = new ThemedPage();

            // 3. Creamos un botón atómico tematizado
            ThemedButton toggleThemeBtn = new ThemedButton("Alternar a Dark Theme");

            // 4. Lógica para cambiar de tema al hacer clic
            toggleThemeBtn.addActionListener(e -> {
                ThemeManager manager = ThemeManager.getInstance();
                if (manager.getCurrentTheme() instanceof LightTheme) {
                    manager.setTheme(new DarkTheme());
                    toggleThemeBtn.setText("Alternar a Light Theme");
                } else {
                    manager.setTheme(new LightTheme());
                    toggleThemeBtn.setText("Alternar a Dark Theme");
                }
            });

            // Agregamos el botón a la página y la página a la ventana
            mainPage.add(toggleThemeBtn);
            frame.add(mainPage);

            // Mostramos la ventana
            frame.setVisible(true);
        });
    }
}
