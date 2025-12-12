package com.carental.ui;

import javax.swing.*;
import java.awt.*;

public class ReportsPanel extends JPanel {
    public ReportsPanel() {
        setBackground(new Color(245, 245, 245));
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        createUI();
    }

    private void createUI() {
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(245, 245, 245));

        JLabel titleLabel = new JLabel("Reports & Analytics");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(new Color(44, 62, 80));

        headerPanel.add(titleLabel, BorderLayout.WEST);
        add(headerPanel, BorderLayout.NORTH);

        // Content Panel
        JPanel contentPanel = new JPanel();
        contentPanel.setBackground(new Color(245, 245, 245));
        contentPanel.setLayout(new GridLayout(2, 2, 20, 20));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        contentPanel.add(createReportCard("Revenue Report", "View monthly revenue and income statistics"));
        contentPanel.add(createReportCard("Car Usage Report", "Track car utilization and maintenance"));
        contentPanel.add(createReportCard("Customer Report", "Analyze customer data and preferences"));
        contentPanel.add(createReportCard("Occupancy Report", "View car availability and booking trends"));

        add(contentPanel, BorderLayout.CENTER);
    }

    private JPanel createReportCard(String title, String description) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(52, 152, 219));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
            }
        };
        card.setBackground(Color.WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLabel.setForeground(Color.WHITE);

        JLabel descLabel = new JLabel(description);
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        descLabel.setForeground(new Color(200, 220, 240));

        JButton viewButton = new JButton("View Report");
        viewButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        viewButton.setBackground(Color.WHITE);
        viewButton.setForeground(new Color(52, 152, 219));
        viewButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        viewButton.setMargin(new Insets(5, 15, 5, 15));

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(descLabel);
        card.add(Box.createVerticalGlue());
        card.add(viewButton);

        return card;
    }
}
