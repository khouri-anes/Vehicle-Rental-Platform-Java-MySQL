// MainFrame.java
package com.rental.gui;

import javax.swing.*;
import java.awt.*;
import com.rental.model.User;

public class MainFrame extends JFrame {
    private User currentUser;
    private JTabbedPane tabbedPane;
    private VehiclePanel vehiclePanel;
    private ClientPanel clientPanel;
    private ReservationPanel reservationPanel;
    private ReportPanel reportPanel;
    private JMenuBar menuBar;

    public MainFrame() {
        LoginDialog loginDialog = new LoginDialog(this);
        loginDialog.setVisible(true);

        currentUser = loginDialog.getAuthenticatedUser();
        if (currentUser == null) {
            System.exit(0);
        }

        setTitle("Vehicle Rental Management System - " + currentUser.getRole());
        setSize(1024, 768);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initComponents();
        layoutComponents();
        setupMenu();
        
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        tabbedPane = new JTabbedPane();
        vehiclePanel = new VehiclePanel();
        clientPanel = new ClientPanel();
        reservationPanel = new ReservationPanel();
        reportPanel = new ReportPanel();

        // Add panels based on user role
        tabbedPane.addTab("Vehicles", vehiclePanel);
        tabbedPane.addTab("Clients", clientPanel);
        tabbedPane.addTab("Reservations", reservationPanel);
        
        if ("administrateur".equals(currentUser.getRole())) {
            tabbedPane.addTab("Reports", reportPanel);
        }
    }

    private void layoutComponents() {
        setLayout(new BorderLayout());
        add(tabbedPane, BorderLayout.CENTER);
    }

    private void setupMenu() {
        menuBar = new JMenuBar();
        
        // File menu
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);
        
        // Help menu
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> showAboutDialog());
        helpMenu.add(aboutItem);
        
        menuBar.add(fileMenu);
        menuBar.add(helpMenu);
        
        setJMenuBar(menuBar);
    }

    private void showAboutDialog() {
        JOptionPane.showMessageDialog(this,
            "Vehicle Rental Management System\nVersion 1.0\n© 2024",
            "About",
            JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new MainFrame().setVisible(true);
        });
    }