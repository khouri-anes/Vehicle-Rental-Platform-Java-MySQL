package com.rental;

import com.rental.gui.LoginDialog;
import com.rental.gui.MainFrame;
import com.rental.model.User;
import com.rental.util.DatabaseConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.SQLException;

public class RentalSystemLauncher {
    public static void main(String[] args) {
        // Set the look and feel to the system default
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Test database connection at startup
        testDatabaseConnection();

        // Launch the application on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            try {
                launchApplication();
            } catch (Exception e) {
                handleStartupError(e);
            }
        });
    }

    private static void launchApplication() {
        // Create and configure the splash screen
        SplashScreen splash = showSplashScreen();

        try {
            // Simulate initialization tasks
            Thread.sleep(2000);

            // Show login dialog
            LoginDialog loginDialog = new LoginDialog(null);  // Changed to pass null as parent
            loginDialog.setLocationRelativeTo(null);
            loginDialog.setVisible(true);

            // If login is successful, show main frame
            if (loginDialog.isSucceeded()) {
                User authenticatedUser = loginDialog.getAuthenticatedUser();
                MainFrame mainFrame = new MainFrame(authenticatedUser);  // Pass the authenticated user
                mainFrame.setVisible(true);
            } else {
                System.exit(0);
            }

        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            // Dispose of splash screen
            if (splash != null) {
                splash.dispose();
            }
        }
    }

    private static SplashScreen showSplashScreen() {
        SplashScreen splash = new SplashScreen();
        splash.setVisible(true);
        return splash;
    }

    private static void testDatabaseConnection() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            System.out.println("Database connection successful");
        } catch (SQLException e) {
            handleDatabaseError(e);
        }
    }

    private static void handleDatabaseError(SQLException e) {
        SwingUtilities.invokeLater(() -> {
            JOptionPane.showMessageDialog(null,
                    "Erreur de connexion à la base de données:\n" + e.getMessage(),
                    "Erreur de Base de Données",
                    JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        });
    }

    private static void handleStartupError(Exception e) {
        JOptionPane.showMessageDialog(null,
                "Erreur lors du démarrage de l'application:\n" + e.getMessage(),
                "Erreur de Démarrage",
                JOptionPane.ERROR_MESSAGE);
        System.exit(1);
    }
}

// Internal SplashScreen class
class SplashScreen extends JWindow {
    public SplashScreen() {
        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(Color.WHITE);

        // Add application name
        JLabel appLabel = new JLabel("Système de Location de Véhicules", SwingConstants.CENTER);
        appLabel.setFont(new Font("Arial", Font.BOLD, 24));
        content.add(appLabel, BorderLayout.CENTER);

        // Add loading text
        JLabel loadingLabel = new JLabel("Chargement...", SwingConstants.CENTER);
        loadingLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        content.add(loadingLabel, BorderLayout.SOUTH);

        // Add border and size the window
        content.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        setContentPane(content);
        setSize(400, 200);
        setLocationRelativeTo(null);
    }
}
