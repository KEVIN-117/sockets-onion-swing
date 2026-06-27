package ui.atoms;

import javax.swing.JButton;

import config.ThemeBinder;
import config.theme.interfaces.Theme;
import config.theme.interfaces.ThemeObserver;

public class ThemedButton extends JButton implements ThemeObserver {

    public ThemedButton(String text) {
        super(text);
        // Desactivamos el pintado predeterminado para que nuestros colores destaquen
        this.setContentAreaFilled(false);
        this.setOpaque(true);
        this.setFocusPainted(false);
        
        // Nos suscribimos a los cambios de tema de forma automática
        ThemeBinder.bind(this, this);
    }

    @Override
    public void onThemeChanged(Theme newTheme) {
        this.setBackground(newTheme.getButtonBackgroundColor());
        this.setForeground(newTheme.getButtonTextColor());
        this.setFont(newTheme.getFont());
        this.repaint();
    }
}
