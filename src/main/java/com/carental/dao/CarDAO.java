package com.carental.dao;

import com.carental.database.DatabaseConnection;
import com.carental.models.Car;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarDAO {

    public boolean addCar(Car car) {
        String sql = "INSERT INTO cars (licensePlate, brand, model, year, color, carType, dailyRate, status, fuelType, mileage, transmission, seatingCapacity, lastServiceDate) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, car.getLicensePlate());
            pstmt.setString(2, car.getBrand());
            pstmt.setString(3, car.getModel());
            pstmt.setInt(4, car.getYear());
            pstmt.setString(5, car.getColor());
            pstmt.setString(6, car.getCarType());
            pstmt.setDouble(7, car.getDailyRate());
            pstmt.setString(8, car.getStatus());
            pstmt.setString(9, car.getFuelType());
            pstmt.setInt(10, car.getMileage());
            pstmt.setString(11, car.getTransmission());
            pstmt.setInt(12, car.getSeatingCapacity());
            pstmt.setLong(13, car.getLastServiceDate());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error adding car: " + e.getMessage());
            return false;
        }
    }

    public Car getCarById(int id) {
        String sql = "SELECT * FROM cars WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToCar(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error getting car: " + e.getMessage());
        }
        return null;
    }

    public List<Car> getAllCars() {
        List<Car> cars = new ArrayList<>();
        String sql = "SELECT * FROM cars";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                cars.add(mapResultSetToCar(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting cars: " + e.getMessage());
        }
        return cars;
    }

    public List<Car> getAvailableCars() {
        List<Car> cars = new ArrayList<>();
        String sql = "SELECT * FROM cars WHERE status = 'available'";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                cars.add(mapResultSetToCar(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting available cars: " + e.getMessage());
        }
        return cars;
    }

    public List<Car> searchCars(String search) {
        List<Car> cars = new ArrayList<>();
        String sql = "SELECT * FROM cars WHERE brand LIKE ? OR model LIKE ? OR licensePlate LIKE ? OR carType LIKE ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            String searchPattern = "%" + search + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);
            pstmt.setString(3, searchPattern);
            pstmt.setString(4, searchPattern);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                cars.add(mapResultSetToCar(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error searching cars: " + e.getMessage());
        }
        return cars;
    }

    public boolean updateCar(Car car) {
        String sql = "UPDATE cars SET brand = ?, model = ?, year = ?, color = ?, carType = ?, dailyRate = ?, status = ?, fuelType = ?, mileage = ?, transmission = ?, seatingCapacity = ?, lastServiceDate = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, car.getBrand());
            pstmt.setString(2, car.getModel());
            pstmt.setInt(3, car.getYear());
            pstmt.setString(4, car.getColor());
            pstmt.setString(5, car.getCarType());
            pstmt.setDouble(6, car.getDailyRate());
            pstmt.setString(7, car.getStatus());
            pstmt.setString(8, car.getFuelType());
            pstmt.setInt(9, car.getMileage());
            pstmt.setString(10, car.getTransmission());
            pstmt.setInt(11, car.getSeatingCapacity());
            pstmt.setLong(12, car.getLastServiceDate());
            pstmt.setInt(13, car.getId());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error updating car: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteCar(int id) {
        String sql = "DELETE FROM cars WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error deleting car: " + e.getMessage());
            return false;
        }
    }

    public boolean updateCarStatus(int carId, String status) {
        String sql = "UPDATE cars SET status = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, status);
            pstmt.setInt(2, carId);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error updating car status: " + e.getMessage());
            return false;
        }
    }

    private Car mapResultSetToCar(ResultSet rs) throws SQLException {
        Car car = new Car();
        car.setId(rs.getInt("id"));
        car.setLicensePlate(rs.getString("licensePlate"));
        car.setBrand(rs.getString("brand"));
        car.setModel(rs.getString("model"));
        car.setYear(rs.getInt("year"));
        car.setColor(rs.getString("color"));
        car.setCarType(rs.getString("carType"));
        car.setDailyRate(rs.getDouble("dailyRate"));
        car.setStatus(rs.getString("status"));
        car.setFuelType(rs.getString("fuelType"));
        car.setMileage(rs.getInt("mileage"));
        car.setTransmission(rs.getString("transmission"));
        car.setSeatingCapacity(rs.getInt("seatingCapacity"));
        car.setLastServiceDate(rs.getLong("lastServiceDate"));
        return car;
    }
}
