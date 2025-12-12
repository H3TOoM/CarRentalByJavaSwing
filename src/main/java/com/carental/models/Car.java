package com.carental.models;

public class Car {
    private int id;
    private String licensePlate;
    private String brand;
    private String model;
    private int year;
    private String color;
    private String carType; // sedan, suv, coupe, hatchback, truck
    private double dailyRate;
    private String status; // available, rented, maintenance, retired
    private String fuelType; // petrol, diesel, hybrid, electric
    private int mileage;
    private String transmission; // automatic, manual
    private int seatingCapacity;
    private long lastServiceDate;

    public Car() {}

    public Car(String licensePlate, String brand, String model, int year, String color, 
               String carType, double dailyRate, String fuelType, int mileage, 
               String transmission, int seatingCapacity) {
        this.licensePlate = licensePlate;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.color = color;
        this.carType = carType;
        this.dailyRate = dailyRate;
        this.status = "available";
        this.fuelType = fuelType;
        this.mileage = mileage;
        this.transmission = transmission;
        this.seatingCapacity = seatingCapacity;
        this.lastServiceDate = System.currentTimeMillis();
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getLicensePlate() { return licensePlate; }
    public void setLicensePlate(String licensePlate) { this.licensePlate = licensePlate; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public String getCarType() { return carType; }
    public void setCarType(String carType) { this.carType = carType; }

    public double getDailyRate() { return dailyRate; }
    public void setDailyRate(double dailyRate) { this.dailyRate = dailyRate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getFuelType() { return fuelType; }
    public void setFuelType(String fuelType) { this.fuelType = fuelType; }

    public int getMileage() { return mileage; }
    public void setMileage(int mileage) { this.mileage = mileage; }

    public String getTransmission() { return transmission; }
    public void setTransmission(String transmission) { this.transmission = transmission; }

    public int getSeatingCapacity() { return seatingCapacity; }
    public void setSeatingCapacity(int seatingCapacity) { this.seatingCapacity = seatingCapacity; }

    public long getLastServiceDate() { return lastServiceDate; }
    public void setLastServiceDate(long lastServiceDate) { this.lastServiceDate = lastServiceDate; }

    @Override
    public String toString() {
        return year + " " + brand + " " + model + " (" + licensePlate + ")";
    }
}
