package com.carental.dao;

import com.carental.database.DatabaseConnection;
import com.carental.models.Rental;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RentalDAO {

    public boolean addRental(Rental rental) {
        String sql = "INSERT INTO rentals (carId, customerId, rentalDate, returnDate, actualReturnDate, totalCost, status, notes, depositAmount, finalAmount) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, rental.getCarId());
            pstmt.setInt(2, rental.getCustomerId());
            pstmt.setLong(3, rental.getRentalDate());
            pstmt.setLong(4, rental.getReturnDate());
            pstmt.setLong(5, rental.getActualReturnDate());
            pstmt.setDouble(6, rental.getTotalCost());
            pstmt.setString(7, rental.getStatus());
            pstmt.setString(8, rental.getNotes());
            pstmt.setDouble(9, rental.getDepositAmount());
            pstmt.setDouble(10, rental.getFinalAmount());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error adding rental: " + e.getMessage());
            return false;
        }
    }

    public Rental getRentalById(int id) {
        String sql = "SELECT * FROM rentals WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToRental(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error getting rental: " + e.getMessage());
        }
        return null;
    }

    public List<Rental> getAllRentals() {
        List<Rental> rentals = new ArrayList<>();
        String sql = "SELECT * FROM rentals";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                rentals.add(mapResultSetToRental(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting rentals: " + e.getMessage());
        }
        return rentals;
    }

    public List<Rental> getRentalsByCustomerId(int customerId) {
        List<Rental> rentals = new ArrayList<>();
        String sql = "SELECT * FROM rentals WHERE customerId = ? ORDER BY rentalDate DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, customerId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                rentals.add(mapResultSetToRental(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting rentals: " + e.getMessage());
        }
        return rentals;
    }

    public List<Rental> getActiveRentals() {
        List<Rental> rentals = new ArrayList<>();
        String sql = "SELECT * FROM rentals WHERE status = 'active'";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                rentals.add(mapResultSetToRental(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting active rentals: " + e.getMessage());
        }
        return rentals;
    }

    public boolean updateRental(Rental rental) {
        String sql = "UPDATE rentals SET carId = ?, customerId = ?, rentalDate = ?, returnDate = ?, actualReturnDate = ?, totalCost = ?, status = ?, notes = ?, depositAmount = ?, finalAmount = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, rental.getCarId());
            pstmt.setInt(2, rental.getCustomerId());
            pstmt.setLong(3, rental.getRentalDate());
            pstmt.setLong(4, rental.getReturnDate());
            pstmt.setLong(5, rental.getActualReturnDate());
            pstmt.setDouble(6, rental.getTotalCost());
            pstmt.setString(7, rental.getStatus());
            pstmt.setString(8, rental.getNotes());
            pstmt.setDouble(9, rental.getDepositAmount());
            pstmt.setDouble(10, rental.getFinalAmount());
            pstmt.setInt(11, rental.getId());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error updating rental: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteRental(int id) {
        String sql = "DELETE FROM rentals WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error deleting rental: " + e.getMessage());
            return false;
        }
    }

    public boolean returnCar(int rentalId, double finalAmount) {
        String sql = "UPDATE rentals SET status = 'returned', actualReturnDate = ?, finalAmount = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, System.currentTimeMillis());
            pstmt.setDouble(2, finalAmount);
            pstmt.setInt(3, rentalId);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error returning car: " + e.getMessage());
            return false;
        }
    }

    private Rental mapResultSetToRental(ResultSet rs) throws SQLException {
        Rental rental = new Rental();
        rental.setId(rs.getInt("id"));
        rental.setCarId(rs.getInt("carId"));
        rental.setCustomerId(rs.getInt("customerId"));
        rental.setRentalDate(rs.getLong("rentalDate"));
        rental.setReturnDate(rs.getLong("returnDate"));
        rental.setActualReturnDate(rs.getLong("actualReturnDate"));
        rental.setTotalCost(rs.getDouble("totalCost"));
        rental.setStatus(rs.getString("status"));
        rental.setNotes(rs.getString("notes"));
        rental.setDepositAmount(rs.getDouble("depositAmount"));
        rental.setFinalAmount(rs.getDouble("finalAmount"));
        return rental;
    }
}
