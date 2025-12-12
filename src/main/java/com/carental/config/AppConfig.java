package com.carental.config;

/**
 * Application Configuration and Constants
 */
public class AppConfig {
    
    // Application Info
    public static final String APP_NAME = "Car Rental Management System";
    public static final String APP_VERSION = "1.0.0";
    public static final String DEVELOPER = "Car Rental Dev Team";
    
    // Database Configuration
    public static final String DB_NAME = "carental.db";
    public static final String DB_URL = "jdbc:sqlite:" + DB_NAME;
    
    // UI Configuration
    public static final int WINDOW_WIDTH = 1200;
    public static final int WINDOW_HEIGHT = 700;
    
    // Color Scheme
    public static final String COLOR_PRIMARY = "#3498db";      // Blue
    public static final String COLOR_SUCCESS = "#2ecc71";      // Green
    public static final String COLOR_DANGER = "#e74c3c";       // Red
    public static final String COLOR_WARNING = "#f39c12";      // Orange
    public static final String COLOR_INFO = "#9b59b6";         // Purple
    public static final String COLOR_LIGHT = "#ecf0f1";        // Light Gray
    public static final String COLOR_DARK = "#2c3e50";         // Dark Gray
    
    // Car Types
    public static final String[] CAR_TYPES = {
        "Sedan", "SUV", "Coupe", "Hatchback", "Truck", "Van", "Convertible", "Minivan"
    };
    
    // Fuel Types
    public static final String[] FUEL_TYPES = {
        "Petrol", "Diesel", "Hybrid", "Electric", "CNG"
    };
    
    // Transmission Types
    public static final String[] TRANSMISSION_TYPES = {
        "Automatic", "Manual"
    };
    
    // Car Status
    public static final String STATUS_AVAILABLE = "available";
    public static final String STATUS_RENTED = "rented";
    public static final String STATUS_MAINTENANCE = "maintenance";
    public static final String STATUS_RETIRED = "retired";
    
    public static final String[] CAR_STATUSES = {
        STATUS_AVAILABLE, STATUS_RENTED, STATUS_MAINTENANCE, STATUS_RETIRED
    };
    
    // Rental Status
    public static final String RENTAL_ACTIVE = "active";
    public static final String RENTAL_RETURNED = "returned";
    public static final String RENTAL_CANCELLED = "cancelled";
    
    public static final String[] RENTAL_STATUSES = {
        RENTAL_ACTIVE, RENTAL_RETURNED, RENTAL_CANCELLED
    };
    
    // User Roles
    public static final String ROLE_ADMIN = "admin";
    public static final String ROLE_STAFF = "staff";
    public static final String ROLE_CUSTOMER = "customer";
    
    public static final String[] USER_ROLES = {
        ROLE_ADMIN, ROLE_STAFF, ROLE_CUSTOMER
    };
    
    // User Status
    public static final String USER_ACTIVE = "active";
    public static final String USER_INACTIVE = "inactive";
    
    public static final String[] USER_STATUSES = {
        USER_ACTIVE, USER_INACTIVE
    };
    
    // Customer Status
    public static final String CUSTOMER_ACTIVE = "active";
    public static final String CUSTOMER_INACTIVE = "inactive";
    public static final String CUSTOMER_BLOCKED = "blocked";
    
    public static final String[] CUSTOMER_STATUSES = {
        CUSTOMER_ACTIVE, CUSTOMER_INACTIVE, CUSTOMER_BLOCKED
    };
    
    // Validation Rules
    public static final int MIN_USERNAME_LENGTH = 3;
    public static final int MIN_PASSWORD_LENGTH = 6;
    public static final int MAX_USERNAME_LENGTH = 20;
    public static final int MIN_RENTAL_AGE = 18;
    public static final int MAX_RENTAL_AGE = 100;
    
    // Date Format
    public static final String DATE_FORMAT = "yyyy-MM-dd";
    public static final String DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
    
    // Default Values
    public static final double DEFAULT_DEPOSIT_PERCENTAGE = 0.25; // 25% of total cost
    public static final int DEFAULT_RENTAL_DAYS = 3;
    
    // UI Fonts
    public static final String FONT_FAMILY = "Segoe UI";
    public static final int FONT_SIZE_LARGE = 24;
    public static final int FONT_SIZE_MEDIUM = 14;
    public static final int FONT_SIZE_SMALL = 12;
    
    // Error Messages
    public static final String ERROR_DB_CONNECTION = "Failed to connect to database";
    public static final String ERROR_INVALID_CREDENTIALS = "Invalid username or password";
    public static final String ERROR_USERNAME_EXISTS = "Username already exists";
    public static final String ERROR_INVALID_INPUT = "Please fill in all required fields";
    public static final String ERROR_LICENSE_EXPIRED = "Driver license has expired";
    
    // Success Messages
    public static final String SUCCESS_LOGIN = "Login successful!";
    public static final String SUCCESS_REGISTER = "Account created successfully!";
    public static final String SUCCESS_CAR_ADDED = "Car added successfully!";
    public static final String SUCCESS_CUSTOMER_ADDED = "Customer registered successfully!";
    public static final String SUCCESS_RENTAL_CREATED = "Rental booking created!";
    
    // Pagination
    public static final int ROWS_PER_PAGE = 10;
    
    // Cache Settings
    public static final long CACHE_EXPIRY_TIME = 300000; // 5 minutes
    
    // Reports
    public static final String[] REPORT_TYPES = {
        "Revenue Report",
        "Car Usage Report",
        "Customer Report",
        "Occupancy Report"
    };
}
