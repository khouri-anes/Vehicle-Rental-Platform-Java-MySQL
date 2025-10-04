
// Package: com.rental.gui
// LoginDialog.java
package com.rental.gui;

import javax.swing.*;
import java.awt.*;
import com.rental.dao.UserDAO;
import com.rental.model.User;
import java.sql.SQLException;

public class LoginDialog extends JDialog {
    private JTextField emailField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton cancelButton;
    private UserDAO userDAO;
    private User authenticatedUser;

    public LoginDialog(Frame owner) {
        super(owner, "Login", true);
        userDAO = new UserDAO();
        initComponents();
        layoutComponents();
        pack();
        setLocationRelativeTo(owner);
    }

    private void initComponents() {
        emailField = new JTextField(20);
        passwordField = new JPasswordField(20);
        loginButton = new JButton("Login");
        cancelButton = new JButton("Cancel");

        loginButton.addActionListener(e -> login());
        cancelButton.addActionListener(e -> dispose());
    }

    private void layoutComponents() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // Add components using GridBagLayout
        // ... (layout implementation)

        setContentPane(panel);
    }

    private void login() {
        try {
            String email = emailField.getText();
            String password = new String(passwordField.getPassword());
            
            authenticatedUser = userDAO.authenticate(email, password);
            
            if (authenticatedUser != null) {
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Invalid credentials", 
                    "Login Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Database error: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    public User getAuthenticatedUser() {
        return authenticatedUser;
    }
}