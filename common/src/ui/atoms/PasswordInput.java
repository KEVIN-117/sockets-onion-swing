package ui.atoms;

import javax.swing.JPasswordField;

import config.ThemeBinder;
import config.theme.interfaces.Theme;
import config.theme.interfaces.ThemeObserver;

public class PasswordInput extends JPasswordField implements ThemeObserver {

    public PasswordInput() {
        super();
        this.setOpaque(true);
        ThemeBinder.bind(this, this);
    }
    
    public PasswordInput(String text) {
        super(text);
        this.setOpaque(true);
        ThemeBinder.bind(this, this);
    }

    public PasswordInput(int columns) {
        super(columns);
        this.setOpaque(true);
        ThemeBinder.bind(this, this);
    }

    @Override
    public void onThemeChanged(Theme newTheme) {
        this.setBackground(newTheme.getInputBackgroundColor());
        this.setForeground(newTheme.getInputTextColor());
        this.setFont(newTheme.getFont());
        this.repaint();
    }
}
