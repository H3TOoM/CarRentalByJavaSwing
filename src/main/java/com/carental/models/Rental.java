package com.carental.models;

public class Rental {
    private int id;
    private int carId;
    private int customerId;
    private long rentalDate;
    private long returnDate;
    private long actualReturnDate;
    private double totalCost;
    private String status; // active, returned, cancelled
    private String notes;
    private double depositAmount;
    private double finalAmount;

    public Rental() {}

    public Rental(int carId, int customerId, long rentalDate, long returnDate, double depositAmount) {
        this.carId = carId;
        this.customerId = customerId;
        this.rentalDate = rentalDate;
        this.returnDate = returnDate;
        this.status = "active";
        this.depositAmount = depositAmount;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getCarId() { return carId; }
    public void setCarId(int carId) { this.carId = carId; }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public long getRentalDate() { return rentalDate; }
    public void setRentalDate(long rentalDate) { this.rentalDate = rentalDate; }

    public long getReturnDate() { return returnDate; }
    public void setReturnDate(long returnDate) { this.returnDate = returnDate; }

    public long getActualReturnDate() { return actualReturnDate; }
    public void setActualReturnDate(long actualReturnDate) { this.actualReturnDate = actualReturnDate; }

    public double getTotalCost() { return totalCost; }
    public void setTotalCost(double totalCost) { this.totalCost = totalCost; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public double getDepositAmount() { return depositAmount; }
    public void setDepositAmount(double depositAmount) { this.depositAmount = depositAmount; }

    public double getFinalAmount() { return finalAmount; }
    public void setFinalAmount(double finalAmount) { this.finalAmount = finalAmount; }

    public int getDurationInDays() {
        long actualDate = actualReturnDate > 0 ? actualReturnDate : returnDate;
        return (int) ((actualDate - rentalDate) / (1000 * 60 * 60 * 24)) + 1;
    }

    @Override
    public String toString() {
        return "Rental{" +
                "id=" + id +
                ", carId=" + carId +
                ", customerId=" + customerId +
                ", status='" + status + '\'' +
                '}';
    }
}
