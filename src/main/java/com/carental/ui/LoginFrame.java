package com.carental.ui;

import com.carental.dao.UserDAO;
import com.carental.models.User;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;

public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton registerButton;
    private JLabel statusLabel;
    private UserDAO userDAO;

    public LoginFrame() {
        userDAO = new UserDAO();
        setupFrame();
        createUI();
        setLocationRelativeTo(null);
    }

    private void setupFrame() {
        setTitle("Car Rental System - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setResizable(false);
    }

    private void createUI() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(245, 245, 245));

        // Left panel with gradient
        JPanel leftPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                GradientPaint gradient = new GradientPaint(0, 0, new Color(52, 152, 219), 
                                                           getWidth(), getHeight(), new Color(41, 128, 185));
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        leftPanel.setPreferredSize(new Dimension(400, 600));
        leftPanel.setLayout(new GridBagLayout());

        JLabel titleLabel = new JLabel("Car Rental");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 48));
        titleLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel("Management System");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        subtitleLabel.setForeground(new Color(200, 220, 240));

        JLabel iconLabel = new JLabel("🚗");
        iconLabel.setFont(new Font("Arial", Font.PLAIN, 80));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.insets = new Insets(20, 0, 20, 0);
        gbc.anchor = GridBagConstraints.CENTER;

        leftPanel.add(iconLabel, gbc);
        leftPanel.add(titleLabel, gbc);
        leftPanel.add(subtitleLabel, gbc);

        // Right panel with login form
        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(new Color(245, 245, 245));
        rightPanel.setLayout(new GridBagLayout());
        rightPanel.setBorder(BorderFactory.createEmptyBorder(50, 40, 50, 40));

        gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 0, 10, 0);

        // Title
        JLabel formTitleLabel = new JLabel("Welcome Back");
        formTitleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        formTitleLabel.setForeground(new Color(44, 62, 80));
        rightPanel.add(formTitleLabel, gbc);

        JLabel subtitleLabel2 = new JLabel("Please login to your account");
        subtitleLabel2.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel2.setForeground(new Color(127, 140, 141));
        rightPanel.add(subtitleLabel2, gbc);

        // Spacing
        gbc.insets = new Insets(20, 0, 10, 0);
        rightPanel.add(Box.createVerticalStrut(20), gbc);

        // Username
        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        usernameLabel.setForeground(new Color(44, 62, 80));
        rightPanel.add(usernameLabel, gbc);

        usernameField = new JTextField();
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        usernameField.setPreferredSize(new Dimension(300, 40));
        usernameField.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199), 2));
        gbc.insets = new Insets(5, 0, 15, 0);
        rightPanel.add(usernameField, gbc);

        // Password
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        passwordLabel.setForeground(new Color(44, 62, 80));
        gbc.insets = new Insets(10, 0, 10, 0);
        rightPanel.add(passwordLabel, gbc);

        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passwordField.setPreferredSize(new Dimension(300, 40));
        passwordField.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199), 2));
        gbc.insets = new Insets(5, 0, 20, 0);
        rightPanel.add(passwordField, gbc);

        // Buttons Panel
        JPanel buttonsPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        buttonsPanel.setBackground(new Color(245, 245, 245));

        loginButton = new JButton("Login");
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        loginButton.setBackground(new Color(52, 152, 219));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        loginButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                loginButton.setBackground(new Color(41, 128, 185));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                loginButton.setBackground(new Color(52, 152, 219));
            }
        });

        registerButton = new JButton("Create Account");
        registerButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        registerButton.setBackground(new Color(46, 204, 113));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFocusPainted(false);
        registerButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        registerButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                registerButton.setBackground(new Color(39, 174, 96));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                registerButton.setBackground(new Color(46, 204, 113));
            }
        });

        buttonsPanel.add(loginButton);
        buttonsPanel.add(registerButton);

        gbc.insets = new Insets(10, 0, 20, 0);
        rightPanel.add(buttonsPanel, gbc);

        // Status Label
        statusLabel = new JLabel(" ");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statusLabel.setForeground(new Color(231, 76, 60));
        rightPanel.add(statusLabel, gbc);

        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(rightPanel, BorderLayout.CENTER);

        add(mainPanel);

        // Add event listeners
        loginButton.addActionListener(e -> handleLogin());
        registerButton.addActionListener(e -> showRegisterDialog());
        passwordField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    handleLogin();
                }
            }
        });
    }

    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            statusLabel.setText("Please fill in all fields");
            return;
        }

        try {
            if (userDAO.authenticate(username, password)) {
                User user = userDAO.getUserByUsername(username);
                if (user != null) {
                    new DashboardFrame(user);
                    dispose();
                } else {
                    statusLabel.setText("Error: User not found");
                }
            } else {
                statusLabel.setText("Invalid username or password");
                passwordField.setText("");
            }
        } catch (Exception e) {
            statusLabel.setText("Database error: " + e.getMessage());
            System.err.println("Login error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void showRegisterDialog() {
        JDialog registerDialog = new JDialog(this, "Create New Account", true);
        registerDialog.setSize(500, 400);
        registerDialog.setLocationRelativeTo(this);
        registerDialog.setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 245, 245));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 0, 5, 0);

        // Title
        JLabel titleLabel = new JLabel("Create New Account");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        panel.add(titleLabel, gbc);

        // Username
        panel.add(new JLabel("Username:"), gbc);
        JTextField regUsernameField = new JTextField(20);
        regUsernameField.setPreferredSize(new Dimension(400, 30));
        panel.add(regUsernameField, gbc);

        // Password
        panel.add(new JLabel("Password:"), gbc);
        JPasswordField regPasswordField = new JPasswordField(20);
        regPasswordField.setPreferredSize(new Dimension(400, 30));
        panel.add(regPasswordField, gbc);

        // Email
        panel.add(new JLabel("Email:"), gbc);
        JTextField emailField = new JTextField(20);
        emailField.setPreferredSize(new Dimension(400, 30));
        panel.add(emailField, gbc);

        // Phone
        panel.add(new JLabel("Phone:"), gbc);
        JTextField phoneField = new JTextField(20);
        phoneField.setPreferredSize(new Dimension(400, 30));
        panel.add(phoneField, gbc);

        // Status Label
        JLabel statusRegLabel = new JLabel(" ");
        statusRegLabel.setForeground(new Color(231, 76, 60));
        panel.add(statusRegLabel, gbc);

        // Buttons
        JPanel buttonsPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        JButton createButton = new JButton("Create Account");
        createButton.setBackground(new Color(46, 204, 113));
        createButton.setForeground(Color.WHITE);
        createButton.setFocusPainted(false);

        JButton cancelButton = new JButton("Cancel");
        cancelButton.setBackground(new Color(149, 165, 166));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFocusPainted(false);

        createButton.addActionListener(e -> {
            try {
                String newUsername = regUsernameField.getText().trim();
                String newPassword = new String(regPasswordField.getPassword());
                String email = emailField.getText().trim();
                String phone = phoneField.getText().trim();

                if (newUsername.isEmpty() || newPassword.isEmpty()) {
                    statusRegLabel.setText("Username and password are required");
                    statusRegLabel.setForeground(new Color(231, 76, 60));
                    return;
                }

                User newUser = new User(newUsername, newPassword, email, phone, "customer");
                boolean success = userDAO.addUser(newUser);
                
                if (success) {
                    statusRegLabel.setText("Account created successfully!");
                    statusRegLabel.setForeground(new Color(46, 204, 113));
                    JOptionPane.showMessageDialog(registerDialog, "Account created successfully!\nYou can now login.", "Success", JOptionPane.INFORMATION_MESSAGE);
                    registerDialog.dispose();
                    // Clear login fields
                    usernameField.setText("");
                    passwordField.setText("");
                } else {
                    statusRegLabel.setText("Failed to create account. Username may already exist.");
                    statusRegLabel.setForeground(new Color(231, 76, 60));
                }
            } catch (Exception ex) {
                statusRegLabel.setText("Error: " + ex.getMessage());
                statusRegLabel.setForeground(new Color(231, 76, 60));
                System.err.println("Registration error: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        cancelButton.addActionListener(e -> registerDialog.dispose());

        buttonsPanel.add(createButton);
        buttonsPanel.add(cancelButton);
        panel.add(buttonsPanel, gbc);

        registerDialog.add(panel);
        registerDialog.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
