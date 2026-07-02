package ui.molecules;

import java.awt.BorderLayout;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import config.ThemeBinder;
import config.theme.interfaces.Theme;
import config.theme.interfaces.ThemeObserver;
import ui.atoms.Label;

public class FormField extends JPanel implements ThemeObserver {

    private Label label;
    private JComponent input;

    public FormField(String labelText, JComponent inputComponent) {
        this.setLayout(new BorderLayout(0, 5));
        this.setBorder(new EmptyBorder(5, 5, 5, 5));
        this.setOpaque(true);
        
        this.label = new Label(labelText);
        this.input = inputComponent;
        
        this.add(label, BorderLayout.NORTH);
        this.add(input, BorderLayout.CENTER);
        
        ThemeBinder.bind(this, this);
    }

    public String getLabelText() {
        return label.getText();
    }

    public JComponent getInputComponent() {
        return input;
    }

    @Override
    public void onThemeChanged(Theme newTheme) {
        this.setBackground(newTheme.getBackgroundColor());
        this.repaint();
    }
}
