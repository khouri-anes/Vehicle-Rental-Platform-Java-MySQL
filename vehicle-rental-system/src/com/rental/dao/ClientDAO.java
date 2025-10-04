// ClientDAO.java
package com.rental.dao;

import com.rental.model.Client;
import com.rental.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClientDAO {
    public Client getClientById(int id) throws SQLException {
        String query = "SELECT * FROM clients WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return extractClientFromResultSet(rs);
                }
            }
        }
        return null;
    }

    public List<Client> getAllClients() throws SQLException {
        List<Client> clients = new ArrayList<>();
        String query = "SELECT * FROM clients";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                clients.add(extractClientFromResultSet(rs));
            }
        }
        return clients;
    }

    public List<Client> searchClients(String searchTerm) throws SQLException {
        List<Client> clients = new ArrayList<>();
        String query = "SELECT * FROM clients WHERE first_name LIKE ? OR last_name LIKE ? " +
                      "OR email LIKE ? OR phone LIKE ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            String searchPattern = "%" + searchTerm + "%";
            for (int i = 1; i <= 4; i++) {
                stmt.setString(i, searchPattern);
            }
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    clients.add(extractClientFromResultSet(rs));
                }
            }
        }
        return clients;
    }

    public void addClient(Client client) throws SQLException {
        String query = "INSERT INTO clients (first_name, last_name, email, phone, address, " +
                      "driver_license, date_of_birth, registration_date) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            
            setClientParameters(stmt, client);
            stmt.executeUpdate();
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    client.setId(generatedKeys.getInt(1));
                }
            }
        }
    }

    public void updateClient(Client client) throws SQLException {
        String query = "UPDATE clients SET first_name = ?, last_name = ?, email = ?, " +
                      "phone = ?, address = ?, driver_license = ?, date_of_birth = ?, " +
                      "registration_date = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            setClientParameters(stmt, client);
            stmt.setInt(9, client.getId());
            stmt.executeUpdate();
        }
    }

    public void deleteClient(int id) throws SQLException {
        String query = "DELETE FROM clients WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    private Client extractClientFromResultSet(ResultSet rs) throws SQLException {
        return new Client(
            rs.getInt("id"),
            rs.getString("first_name"),
            rs.getString("last_name"),
            rs.getString("email"),
            rs.getString("phone"),
            rs.getString("address"),
            rs.getString("driver_license"),
            rs.getDate("date_of_birth"),
            rs.getDate("registration_date")
        );
    }

    private void setClientParameters(PreparedStatement stmt, Client client) throws SQLException {
        stmt.setString(1, client.getFirstName());
        stmt.setString(2, client.getLastName());
        stmt.setString(3, client.getEmail());
        stmt.setString(4, client.getPhone());
        stmt.setString(5, client.getAddress());
        stmt.setString(6, client.getDriverLicense());
        stmt.setDate(7, new java.sql.Date(client.getDateOfBirth().getTime()));
        stmt.setDate(8, new java.sql.Date(client.getRegistrationDate().getTime()));
    }
}