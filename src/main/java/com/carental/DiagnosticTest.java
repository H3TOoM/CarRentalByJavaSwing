package com.carental;

import java.io.File;
import java.sql.*;

public class DiagnosticTest {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║   Car Rental System - Diagnostic Test                       ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");
        
        // Test 1: Check Java version
        System.out.println("1️⃣  Java Version Check");
        System.out.println("   Java Version: " + System.getProperty("java.version"));
        System.out.println("   Java Vendor: " + System.getProperty("java.vendor"));
        System.out.println("   ✓ Passed\n");
        
        // Test 2: Check SQLite JDBC availability
        System.out.println("2️⃣  SQLite JDBC Driver Check");
        try {
            Class.forName("org.sqlite.JDBC");
            System.out.println("   ✓ SQLite JDBC driver found");
        } catch (ClassNotFoundException e) {
            System.out.println("   ✗ SQLite JDBC driver NOT found: " + e.getMessage());
            System.out.println("   Make sure sqlite-jdbc JAR is in the classpath\n");
            return;
        }
        System.out.println("   ✓ Passed\n");
        
        // Test 3: Database file check
        System.out.println("3️⃣  Database File Check");
        File dbFile = new File("carental.db");
        if (dbFile.exists()) {
            System.out.println("   Database file exists: carental.db");
            System.out.println("   File size: " + dbFile.length() + " bytes");
        } else {
            System.out.println("   Database file does not exist (will be created on first connection)");
        }
        System.out.println("   ✓ Passed\n");
        
        // Test 4: Database connection
        System.out.println("4️⃣  Database Connection Test");
        try {
            String dbUrl = "jdbc:sqlite:carental.db";
            Connection conn = DriverManager.getConnection(dbUrl);
            System.out.println("   ✓ Connected to: " + dbUrl);
            
            // Test 5: Check if tables exist
            System.out.println("\n5️⃣  Database Tables Check");
            DatabaseMetaData metaData = conn.getMetaData();
            ResultSet tables = metaData.getTables(null, null, "%", new String[]{"TABLE"});
            
            int tableCount = 0;
            while (tables.next()) {
                String tableName = tables.getString("TABLE_NAME");
                System.out.println("   ✓ Table found: " + tableName);
                tableCount++;
            }
            
            if (tableCount == 0) {
                System.out.println("   No tables found (will be created on first run)");
            }
            System.out.println("   ✓ Passed\n");
            
            // Test 6: Test basic INSERT/SELECT
            System.out.println("6️⃣  Database Operations Test");
            try {
                // Create test table
                Statement stmt = conn.createStatement();
                stmt.execute("CREATE TABLE IF NOT EXISTS test_table (id INTEGER PRIMARY KEY, name TEXT)");
                System.out.println("   ✓ Create table: SUCCESS");
                
                // Test insert
                stmt.execute("DELETE FROM test_table");
                stmt.execute("INSERT INTO test_table (name) VALUES ('Test Record')");
                System.out.println("   ✓ Insert record: SUCCESS");
                
                // Test select
                ResultSet rs = stmt.executeQuery("SELECT COUNT(*) as count FROM test_table");
                if (rs.next()) {
                    int count = rs.getInt("count");
                    System.out.println("   ✓ Select records: SUCCESS (found " + count + " records)");
                }
                
                // Cleanup
                stmt.execute("DROP TABLE test_table");
                System.out.println("   ✓ Cleanup: SUCCESS");
                
            } catch (SQLException e) {
                System.out.println("   ✗ Database operation failed: " + e.getMessage());
                return;
            }
            System.out.println("   ✓ Passed\n");
            
            conn.close();
            
        } catch (SQLException e) {
            System.out.println("   ✗ Database connection failed!");
            System.out.println("   Error: " + e.getMessage());
            e.printStackTrace();
            return;
        }
        
        // Final summary
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║   ✓ All diagnostic tests PASSED                            ║");
        System.out.println("║   The application is ready to run!                         ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }
}
