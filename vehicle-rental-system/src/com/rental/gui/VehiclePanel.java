 // Package: com.rental.gui
// VehiclePanel.java
package com.rental.gui;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;
import com.rental.dao.VehicleDAO;
import com.rental.model.Vehicle;

public class VehiclePanel extends JPanel {
    private JTable vehicleTable;
    private JTextField searchField;
    private JButton searchButton;
    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;
    private VehicleDAO vehicleDAO;
    private DefaultTableModel tableModel;

    public VehiclePanel() {
        vehicleDAO = new VehicleDAO();
        initComponents();
        layoutComponents();
        loadVehicles();
    }

    private void initComponents() {
        // Create table model with columns
        String[] columns = {"ID", "Brand", "Model", "Year", "Type", "Fuel", "Daily Rate", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        vehicleTable = new JTable(tableModel);
        searchField = new JTextField(20);
        searchButton = new JButton("Search");
        addButton = new JButton("Add Vehicle");
        editButton = new JButton("Edit");
        deleteButton = new JButton("Delete");

        // Add action listeners
        searchButton.addActionListener(e -> searchVehicles());
        addButton.addActionListener(e -> showAddVehicleDialog());
        editButton.addActionListener(e -> editSelectedVehicle());
        deleteButton.addActionListener(e -> deleteSelectedVehicle());
    }

    private void layoutComponents() {
        setLayout(new BorderLayout());

        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);

        // Top panel combining search and buttons
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(searchPanel, BorderLayout.WEST);
        topPanel.add(buttonPanel, BorderLayout.EAST);

        // Main layout
        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(vehicleTable), BorderLayout.CENTER);
    }

    private void loadVehicles() {
        try {
            List<Vehicle> vehicles = vehicleDAO.getAllVehicles();
            updateTableModel(vehicles);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Error loading vehicles: " + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private void searchVehicles() {
        try {
            String searchTerm = searchField.getText().trim();
            List<Vehicle> vehicles = vehicleDAO.searchVehicles(searchTerm);
            updateTableModel(vehicles);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Error searching vehicles: " + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateTableModel(List<Vehicle> vehicles) {
        tableModel.setRowCount(0);
        for (Vehicle vehicle : vehicles) {
            tableModel.addRow(new Object[]{
                vehicle.getId(),
                vehicle.getBrand(),
                vehicle.getModel(),
                vehicle.getYear(),
                vehicle.getType(),
                vehicle.getFuel(),
                vehicle.getDailyRate(),
                vehicle.getStatus()
            });
        }
    }

    private void showAddVehicleDialog() {
        VehicleDialog dialog = new VehicleDialog(SwingUtilities.getWindowAncestor(this));
        dialog.setVisible(true);
        if (dialog.getVehicle() != null) {
            loadVehicles(); // Reload the table
        }
    }

    private void editSelectedVehicle() {
        int selectedRow = vehicleTable.getSelectedRow();
        if (selectedRow >= 0) {
            int vehicleId = (int) tableModel.getValueAt(selectedRow, 0);
            try {
                Vehicle vehicle = vehicleDAO.getVehicleById(vehicleId);
                if (vehicle != null) {
                    VehicleDialog dialog = new VehicleDialog(
                        SwingUtilities.getWindowAncestor(this), vehicle);
                    dialog.setVisible(true);
                    if (dialog.getVehicle() != null) {
                        loadVehicles(); // Reload the table
                    }
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this,
                    "Error loading vehicle details: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this,
                "Please select a vehicle to edit",
                "Selection Required",
                JOptionPane.WARNING_MESSAGE);
        }
    }

    private void deleteSelectedVehicle() {
        int selectedRow = vehicleTable.getSelectedRow();
        if (selectedRow >= 0) {
            int vehicleId = (int) tableModel.getValueAt(selectedRow, 0);
            int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this vehicle?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    vehicleDAO.deleteVehicle(vehicleId);
                    loadVehicles(); // Reload the table
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(this,
                        "Error deleting vehicle: " + e.getMessage(),
                        "Database Error",
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this,
                "Please select a vehicle to delete",
                "Selection Required",
                JOptionPane.WARNING_MESSAGE);
        }
    }
}