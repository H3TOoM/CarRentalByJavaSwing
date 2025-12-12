package com.carental;

import com.carental.database.DatabaseConnection;
import com.carental.ui.LoginFrame;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("Car Rental Management System");
        System.out.println("========================================\n");
        
        try {
            System.out.println("✓ Initializing database...");
            // Initialize database connection
            DatabaseConnection.getConnection();
            System.out.println("✓ Database connected successfully!");
            System.out.println("✓ Database file: carental.db\n");
            
            System.out.println("✓ Starting application UI...\n");
            
            // Set look and feel
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            
            // Start the application
            SwingUtilities.invokeLater(() -> {
                LoginFrame loginFrame = new LoginFrame();
                loginFrame.setVisible(true);
            });
            
        } catch (Exception e) {
            System.err.println("\n✗ FATAL ERROR: Could not start application");
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
            
            JOptionPane.showMessageDialog(null, 
                "Failed to start application:\n" + e.getMessage(),
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }
    }
}
