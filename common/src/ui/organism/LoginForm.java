package ui.organism;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import config.ThemeBinder;
import config.theme.interfaces.Theme;
import config.theme.interfaces.ThemeObserver;
import ui.atoms.Button;
import ui.atoms.Title;
import ui.molecules.FormField;

public class LoginForm extends JPanel implements ThemeObserver {

    private Title titleComponent;
    private JPanel fieldsPanel;
    private Button submitButton;

    public LoginForm(String title, List<FormField> fields, String buttonText) {
        this.setLayout(new BorderLayout(0, 20));
        this.setBorder(new EmptyBorder(20, 20, 20, 20));
        this.setOpaque(true);

        // Title
        this.titleComponent = Title.h2(title).bold();
        this.add(titleComponent, BorderLayout.NORTH);

        // Fields
        this.fieldsPanel = new JPanel();
        this.fieldsPanel.setLayout(new GridLayout(fields.size(), 1, 0, 10));
        this.fieldsPanel.setOpaque(false);
        for (FormField field : fields) {
            this.fieldsPanel.add(field);
        }
        this.add(fieldsPanel, BorderLayout.CENTER);

        // Submit Button
        this.submitButton = new Button(buttonText);
        this.add(submitButton, BorderLayout.SOUTH);

        ThemeBinder.bind(this, this);
    }

    public Button getSubmitButton() {
        return submitButton;
    }

    public Title getTitleComponent() {
        return titleComponent;
    }

    @Override
    public void onThemeChanged(Theme newTheme) {
        this.setBackground(newTheme.getBackgroundColor());
        this.repaint();
    }
}
