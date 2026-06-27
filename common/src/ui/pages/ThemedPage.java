package ui.pages;

import javax.swing.JPanel;

import config.ThemeBinder;
import config.theme.interfaces.Theme;
import config.theme.interfaces.ThemeObserver;

public class ThemedPage extends JPanel implements ThemeObserver {

    public ThemedPage() {
        // Use ThemeBinder for automatic lifecycle management
        ThemeBinder.bind(this, this);
    }

    @Override
    public void onThemeChanged(Theme newTheme) {
        this.setBackground(newTheme.getBackgroundColor());
        this.setForeground(newTheme.getTextColor());
        this.setFont(newTheme.getFont());
        this.repaint();
    }

}
