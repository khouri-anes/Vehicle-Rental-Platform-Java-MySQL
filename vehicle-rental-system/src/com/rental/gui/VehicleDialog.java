// VehicleDialog.java
package com.rental.gui;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import com.rental.model.Vehicle;
import com.rental.dao.VehicleDAO;

public class VehicleDialog extends JDialog {
    private JTextField brandField;
    private JTextField modelField;
    private JSpinner yearSpinner;
    private JComboBox<String> typeCombo;
    private JComboBox<String> fuelCombo;
    private JTextField dailyRateField;
    private JComboBox<String> statusCombo;
    private JButton saveButton;
    private JButton cancelButton;
    private Vehicle vehicle;
    private VehicleDAO vehicleDAO;
    private boolean isEditMode;

    public VehicleDialog(Window owner) {
        this(owner, null);
    }

    public VehicleDialog(Window owner, Vehicle vehicle) {
        super(owner, vehicle == null ? "Add Vehicle" : "Edit Vehicle", ModalityType.APPLICATION_MODAL);
        this.vehicle = vehicle;
        this.isEditMode = (vehicle != null);
        this.vehicleDAO = new VehicleDAO();
        
        initComponents();
        layoutComponents();
        if (isEditMode) {
            populateFields();
        }
        
        pack();
        setLocationRelativeTo(owner);
    }

    private void initComponents() {
        brandField = new JTextField(20);
        modelField = new JTextField(20);
        yearSpinner = new JSpinner(new SpinnerNumberModel(2024, 1900, 2024, 1));
        
        String[] types = {"Sedan", "SUV", "Van", "Truck", "Sports"};
        typeCombo = new JComboBox<>(types);
        
        String[] fuels = {"Gasoline", "Diesel", "Electric", "Hybrid"};
        fuelCombo = new JComboBox<>(fuels);
        
        dailyRateField = new JTextField(20);
        
        String[] statuses = {"Available", "Rented", "Maintenance", "Reserved"};
        statusCombo = new JComboBox<>(statuses);
        
        saveButton = new JButton(isEditMode ? "Update" : "Save");
        cancelButton = new JButton("Cancel");

        saveButton.addActionListener(e -> saveVehicle());
        cancelButton.addActionListener(e -> dispose());
    }

    private void layoutComponents() {
        setLayout(new BorderLayout());
        
        JPanel fieldsPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Add form fields
        addFormField(fieldsPanel, "Brand:", brandField, gbc, 0);
        addFormField(fieldsPanel, "Model:", modelField, gbc, 1);
        addFormField(fieldsPanel, "Year:", yearSpinner, gbc, 2);
        addFormField(fieldsPanel, "Type:", typeCombo, gbc, 3);
        addFormField(fieldsPanel, "Fuel:", fuelCombo, gbc, 4);
        addFormField(fieldsPanel, "Daily Rate:", dailyRateField, gbc, 5);
        addFormField(fieldsPanel, "Status:", statusCombo, gbc, 6);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        // Main layout
        add(fieldsPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void addFormField(JPanel panel, String label, JComponent field, 
                            GridBagConstraints gbc, int row) {
        gbc.gridx = 0;
        gbc.gridy = row;
        panel.add(new JLabel(label), gbc);
        
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(field, gbc);
    }

    private void populateFields() {
        brandField.setText(vehicle.getBrand());
        modelField.setText(vehicle.getModel());
        yearSpinner.setValue(vehicle.getYear());
        typeCombo.setSelectedItem(vehicle.getType());
        fuelCombo.setSelectedItem(vehicle.getFuel());
        dailyRateField.setText(vehicle.getDailyRate().toString());
        statusCombo.setSelectedItem(vehicle.getStatus());
    }

    private void saveVehicle() {
        try {
            String brand = brandField.getText().trim();
            String model = modelField.getText().trim();
            int year = (int) yearSpinner.getValue();
            String type = (String) typeCombo.getSelectedItem();
            String fuel = (String) fuelCombo.getSelectedItem();
            BigDecimal dailyRate = new BigDecimal(dailyRateField.getText().trim());
            String status = (String) statusCombo.getSelectedItem();

            if (brand.isEmpty() || model.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Please fill in all required fields",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            Vehicle newVehicle = new Vehicle(
                isEditMode ? vehicle.getId() : 0,
                brand, model, year, type, fuel, dailyRate, status
            );

            if (isEditMode) {
                vehicleDAO.updateVehicle(newVehicle);
            } else {
                vehicleDAO.addVehicle(newVehicle);
            }

            this.vehicle = newVehicle;
            dispose();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Please enter a valid daily rate",
                "Validation Error",
                JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error saving vehicle: " + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    public Vehicle getVehicle() {
        return vehicle;
    }
}
}