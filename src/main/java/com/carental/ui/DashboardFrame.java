package com.carental.ui;

import com.carental.models.User;
import com.carental.dao.CarDAO;
import com.carental.dao.CustomerDAO;
import com.carental.dao.RentalDAO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DashboardFrame extends JFrame {
    private User currentUser;
    private JPanel contentPanel;
    private CardLayout cardLayout;
    private CarDAO carDAO;
    private CustomerDAO customerDAO;
    private RentalDAO rentalDAO;

    public DashboardFrame(User user) {
        this.currentUser = user;
        this.carDAO = new CarDAO();
        this.customerDAO = new CustomerDAO();
        this.rentalDAO = new RentalDAO();
        setupFrame();
        createUI();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void setupFrame() {
        setTitle("Car Rental System - Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    private void createUI() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(245, 245, 245));

        // Header
        JPanel headerPanel = createHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Sidebar
        JPanel sidebarPanel = createSidebarPanel();
        mainPanel.add(sidebarPanel, BorderLayout.WEST);

        // Content Area
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(new Color(245, 245, 245));

        // Add different panels for different sections
        contentPanel.add("dashboard", createDashboardPanel());
        contentPanel.add("cars", new CarManagementPanel());
        contentPanel.add("customers", new CustomerManagementPanel());
        contentPanel.add("rentals", new RentalManagementPanel());
        contentPanel.add("users", currentUser.getRole().equals("admin") ? new UserManagementPanel() : new JPanel());
        contentPanel.add("reports", new ReportsPanel());

        mainPanel.add(contentPanel, BorderLayout.CENTER);
        add(mainPanel);
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(52, 152, 219));
        headerPanel.setPreferredSize(new Dimension(0, 70));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JLabel titleLabel = new JLabel("Car Rental Management System");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        rightPanel.setBackground(new Color(52, 152, 219));

        JLabel userLabel = new JLabel("Welcome, " + currentUser.getUsername());
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        userLabel.setForeground(Color.WHITE);

        JButton logoutButton = new JButton("Logout");
        logoutButton.setBackground(new Color(231, 76, 60));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFocusPainted(false);
        logoutButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        logoutButton.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });

        rightPanel.add(userLabel);
        rightPanel.add(logoutButton);

        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(rightPanel, BorderLayout.EAST);

        return headerPanel;
    }

    private JPanel createSidebarPanel() {
        JPanel sidebarPanel = new JPanel();
        sidebarPanel.setBackground(new Color(44, 62, 80));
        sidebarPanel.setPreferredSize(new Dimension(250, 0));
        sidebarPanel.setLayout(new BoxLayout(sidebarPanel, BoxLayout.Y_AXIS));
        sidebarPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        addSidebarButton(sidebarPanel, "📊 Dashboard", e -> cardLayout.show(contentPanel, "dashboard"));
        addSidebarButton(sidebarPanel, "🚗 Cars", e -> cardLayout.show(contentPanel, "cars"));
        addSidebarButton(sidebarPanel, "👥 Customers", e -> cardLayout.show(contentPanel, "customers"));
        addSidebarButton(sidebarPanel, "📋 Rentals", e -> cardLayout.show(contentPanel, "rentals"));

        if (currentUser.getRole().equals("admin")) {
            addSidebarButton(sidebarPanel, "👤 Users", e -> cardLayout.show(contentPanel, "users"));
        }

        addSidebarButton(sidebarPanel, "📈 Reports", e -> cardLayout.show(contentPanel, "reports"));

        sidebarPanel.add(Box.createVerticalGlue());

        return sidebarPanel;
    }

    private void addSidebarButton(JPanel panel, String text, ActionListener listener) {
        JButton button = new JButton(text);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        button.setBackground(new Color(52, 73, 94));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        button.setHorizontalAlignment(SwingConstants.LEFT);

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(52, 152, 219));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(52, 73, 94));
            }
        });

        button.addActionListener(listener);
        panel.add(button);
        panel.add(Box.createVerticalStrut(5));
    }

    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(245, 245, 245));
        panel.setLayout(new GridLayout(2, 2, 20, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Get data from database
        try {
            int totalCars = carDAO.getAllCars().size();
            int availableCars = (int) carDAO.getAllCars().stream()
                    .filter(car -> "available".equals(car.getStatus()))
                    .count();
            int activeRentals = (int) rentalDAO.getAllRentals().stream()
                    .filter(rental -> "active".equals(rental.getStatus()))
                    .count();
            int totalCustomers = customerDAO.getAllCustomers().size();

            panel.add(createStatCard("Total Cars", String.valueOf(totalCars), new Color(52, 152, 219)));
            panel.add(createStatCard("Available Cars", String.valueOf(availableCars), new Color(46, 204, 113)));
            panel.add(createStatCard("Active Rentals", String.valueOf(activeRentals), new Color(241, 196, 15)));
            panel.add(createStatCard("Total Customers", String.valueOf(totalCustomers), new Color(155, 89, 182)));
        } catch (Exception e) {
            System.err.println("Error loading dashboard data: " + e.getMessage());
            e.printStackTrace();
            // Fallback to default values if there's an error
            panel.add(createStatCard("Total Cars", "0", new Color(52, 152, 219)));
            panel.add(createStatCard("Available Cars", "0", new Color(46, 204, 113)));
            panel.add(createStatCard("Active Rentals", "0", new Color(241, 196, 15)));
            panel.add(createStatCard("Total Customers", "0", new Color(155, 89, 182)));
        }

        return panel;
    }

    private JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(color);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
            }
        };
        card.setBackground(Color.WHITE);
        card.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(20, 0, 10, 0);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        titleLabel.setForeground(Color.WHITE);
        card.add(titleLabel, gbc);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        valueLabel.setForeground(Color.WHITE);
        gbc.insets = new Insets(10, 0, 20, 0);
        card.add(valueLabel, gbc);

        return card;
    }
}
