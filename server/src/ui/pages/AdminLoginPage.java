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
import ui.atoms.PasswordInput;
import ui.molecules.FormField;
import ui.organism.LoginForm;

public class AdminLoginPage extends JPanel implements ThemeObserver {

    private LoginForm loginForm;
    private Input usernameInput;
    private PasswordInput passwordInput;

    public AdminLoginPage() {
        this.setLayout(new GridBagLayout());
        this.setOpaque(true);

        usernameInput = new Input(15);
        passwordInput = new PasswordInput(15);

        List<FormField> fields = new ArrayList<>();
        fields.add(new FormField("Admin Username", usernameInput));
        fields.add(new FormField("Password", passwordInput));

        loginForm = new LoginForm("Server Admin", fields, "Start Server");
        
        loginForm.getSubmitButton().addActionListener(e -> {
            String user = usernameInput.getText();
            String pass = new String(passwordInput.getPassword());
            System.out.println("Attempting admin login: " + user);
            
            if (user.equals("admin") && pass.equals("admin")) {
                JOptionPane.showMessageDialog(this, "Admin Login Successful. Server Starting...");
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials.", "Error", JOptionPane.ERROR_MESSAGE);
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
