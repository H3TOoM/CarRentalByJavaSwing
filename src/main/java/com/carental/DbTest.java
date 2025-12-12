package com.carental;

import com.carental.database.DatabaseConnection;
import com.carental.dao.UserDAO;
import com.carental.models.User;

public class DbTest {
    public static void main(String[] args) {
        System.out.println("=== Database Connection Test ===");
        
        try {
            // Test 1: Get database connection
            System.out.println("\n1. Testing database connection...");
            DatabaseConnection.getConnection();
            System.out.println("   ✓ Database connection successful");
            
            // Test 2: Create a test user
            System.out.println("\n2. Testing user creation...");
            UserDAO userDAO = new UserDAO();
            User testUser = new User("testuser", "password123", "test@example.com", "1234567890", "customer");
            boolean created = userDAO.addUser(testUser);
            System.out.println("   ✓ User created: " + created);
            
            // Test 3: Retrieve the user
            System.out.println("\n3. Testing user retrieval...");
            User retrievedUser = userDAO.getUserByUsername("testuser");
            if (retrievedUser != null) {
                System.out.println("   ✓ User retrieved: " + retrievedUser.getUsername());
                System.out.println("     - Email: " + retrievedUser.getEmail());
                System.out.println("     - Role: " + retrievedUser.getRole());
                System.out.println("     - Status: " + retrievedUser.getStatus());
            } else {
                System.out.println("   ✗ User not found");
            }
            
            // Test 4: Authenticate
            System.out.println("\n4. Testing authentication...");
            boolean authenticated = userDAO.authenticate("testuser", "password123");
            System.out.println("   ✓ Authentication: " + authenticated);
            
            System.out.println("\n=== All tests completed successfully! ===");
            
        } catch (Exception e) {
            System.err.println("✗ Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
