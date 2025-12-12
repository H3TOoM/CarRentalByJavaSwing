package com.carental.database;

import java.sql.*;

public class DatabaseConnection {
    private static final String DB_URL = "jdbc:sqlite:carental.db";
    private static Connection connection;

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(DB_URL);
            connection.setAutoCommit(true);
            initializeDatabase();
        }
        return connection;
    }

    public static void initializeDatabase() {
        try {
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(DB_URL);
                connection.setAutoCommit(true);
            }
            Statement stmt = connection.createStatement();

            // Users Table
            stmt.execute("CREATE TABLE IF NOT EXISTS users (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "username TEXT UNIQUE NOT NULL," +
                    "password TEXT NOT NULL," +
                    "email TEXT," +
                    "phone TEXT," +
                    "role TEXT DEFAULT 'customer'," +
                    "status TEXT DEFAULT 'active'," +
                    "createdDate LONG" +
                    ")");

            // Customers Table
            stmt.execute("CREATE TABLE IF NOT EXISTS customers (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "firstName TEXT NOT NULL," +
                    "lastName TEXT NOT NULL," +
                    "email TEXT," +
                    "phone TEXT NOT NULL," +
                    "address TEXT," +
                    "licenseNumber TEXT UNIQUE NOT NULL," +
                    "licenseExpiry LONG," +
                    "licenseCountry TEXT," +
                    "age INTEGER," +
                    "status TEXT DEFAULT 'active'," +
                    "registrationDate LONG" +
                    ")");

            // Cars Table
            stmt.execute("CREATE TABLE IF NOT EXISTS cars (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "licensePlate TEXT UNIQUE NOT NULL," +
                    "brand TEXT NOT NULL," +
                    "model TEXT NOT NULL," +
                    "year INTEGER," +
                    "color TEXT," +
                    "carType TEXT," +
                    "dailyRate REAL," +
                    "status TEXT DEFAULT 'available'," +
                    "fuelType TEXT," +
                    "mileage INTEGER," +
                    "transmission TEXT," +
                    "seatingCapacity INTEGER," +
                    "lastServiceDate LONG" +
                    ")");

            // Rentals Table
            stmt.execute("CREATE TABLE IF NOT EXISTS rentals (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "carId INTEGER NOT NULL," +
                    "customerId INTEGER NOT NULL," +
                    "rentalDate LONG," +
                    "returnDate LONG," +
                    "actualReturnDate LONG," +
                    "totalCost REAL," +
                    "status TEXT DEFAULT 'active'," +
                    "notes TEXT," +
                    "depositAmount REAL," +
                    "finalAmount REAL," +
                    "FOREIGN KEY (carId) REFERENCES cars(id)," +
                    "FOREIGN KEY (customerId) REFERENCES customers(id)" +
                    ")");

            // Payments Table
            stmt.execute("CREATE TABLE IF NOT EXISTS payments (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "rentalId INTEGER NOT NULL," +
                    "amount REAL," +
                    "paymentDate LONG," +
                    "paymentMethod TEXT," +
                    "status TEXT DEFAULT 'completed'," +
                    "FOREIGN KEY (rentalId) REFERENCES rentals(id)" +
                    ")");

            stmt.close();
            System.out.println("Database initialized successfully!");
        } catch (SQLException e) {
            System.err.println("Error initializing database: " + e.getMessage());
        }
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            System.err.println("Error closing connection: " + e.getMessage());
        }
    }
}
