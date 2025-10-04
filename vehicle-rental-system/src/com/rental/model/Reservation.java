// Reservation.java
package com.rental.model;

import java.math.BigDecimal;
import java.util.Date;

public class Reservation {
    private int id;
    private int clientId;
    private int vehicleId;
    private Date startDate;
    private Date endDate;
    private BigDecimal totalCost;
    private String status; // PENDING, CONFIRMED, CANCELLED, COMPLETED
    private Date reservationDate;
    private String paymentStatus;
    private String notes;

    public Reservation(int id, int clientId, int vehicleId, Date startDate, Date endDate,
                      BigDecimal totalCost, String status, Date reservationDate,
                      String paymentStatus, String notes) {
        this.id = id;
        this.clientId = clientId;
        this.vehicleId = vehicleId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalCost = totalCost;
        this.status = status;
        this.reservationDate = reservationDate;
        this.paymentStatus = paymentStatus;
        this.notes = notes;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getClientId() { return clientId; }
    public void setClientId(int clientId) { this.clientId = clientId; }

    public int getVehicleId() { return vehicleId; }
    public void setVehicleId(int vehicleId) { this.vehicleId = vehicleId; }

    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }

    public Date getEndDate() { return endDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }

    public BigDecimal getTotalCost() { return totalCost; }
    public void setTotalCost(BigDecimal totalCost) { this.totalCost = totalCost; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Date getReservationDate() { return reservationDate; }
    public void setReservationDate(Date reservationDate) { this.reservationDate = reservationDate; }

    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
