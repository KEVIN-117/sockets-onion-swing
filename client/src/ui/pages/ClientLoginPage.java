package ui.pages;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.JPanel;

import config.ThemeBinder;
import config.theme.interfaces.Theme;
import config.theme.interfaces.ThemeObserver;
import ui.atoms.Input;
import ui.molecules.FormField;
import ui.organism.LoginForm;

public class ClientLoginPage extends JPanel implements ThemeObserver {

    private LoginForm loginForm;
    private Input usernameInput;

    public ClientLoginPage() {
        this.setLayout(new GridBagLayout());
        this.setOpaque(true);

        usernameInput = new Input(15);

        List<FormField> fields = new ArrayList<>();
        fields.add(new FormField("Username", usernameInput));

        loginForm = new LoginForm("Connect to Server", fields, "Connect");
        
        loginForm.getSubmitButton().addActionListener(e -> {
            String user = usernameInput.getText();
            System.out.println("Attempting client connection: " + user);
            if (!user.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Connecting to network as: " + user);
            } else {
                JOptionPane.showMessageDialog(this, "Username cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        this.add(loginForm, gbc);

        ThemeBinder.bind(this, this);
    }

    @Override
    public void onThemeChanged(Theme newTheme) {
        this.setBackground(newTheme.getBackgroundColor());
        this.repaint();
    }
}
