package ui.atoms;

import javax.swing.JLabel;

import config.ThemeBinder;
import config.theme.interfaces.Theme;
import config.theme.interfaces.ThemeObserver;

public class Label extends JLabel implements ThemeObserver {

    public Label(String text) {
        super(text);
        this.setOpaque(true);

        ThemeBinder.bind(this, this);
    }

    @Override
    public void onThemeChanged(Theme newTheme) {
        this.setBackground(newTheme.getLabelBackgroundColor());
        this.setForeground(newTheme.getLabelTextColor());
        this.setFont(newTheme.getFont());
        this.repaint();
    }
}
