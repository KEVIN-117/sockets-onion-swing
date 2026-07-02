package ui.atoms;

import javax.swing.JTextField;

import config.ThemeBinder;
import config.theme.interfaces.Theme;
import config.theme.interfaces.ThemeObserver;

public class Input extends JTextField implements ThemeObserver {

    public Input() {
        super();
        this.setOpaque(true);
        ThemeBinder.bind(this, this);
    }

    public Input(String text) {
        super(text);
        this.setOpaque(true);
        ThemeBinder.bind(this, this);
    }

    public Input(int columns) {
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
