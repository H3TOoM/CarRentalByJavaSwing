package com.carental.ui;

import com.carental.dao.RentalDAO;
import com.carental.dao.CarDAO;
import com.carental.dao.CustomerDAO;
import com.carental.models.Rental;
import com.carental.models.Car;
import com.carental.models.Customer;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class RentalManagementPanel extends JPanel {
    private RentalDAO rentalDAO;
    private CarDAO carDAO;
    private CustomerDAO customerDAO;
    private JTable rentalsTable;
    private DefaultTableModel tableModel;

    public RentalManagementPanel() {
        rentalDAO = new RentalDAO();
        carDAO = new CarDAO();
        customerDAO = new CustomerDAO();
        setBackground(new Color(245, 245, 245));
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        createUI();
        loadRentals();
    }

    private void createUI() {
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(245, 245, 245));

        JLabel titleLabel = new JLabel("Rental Management");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(new Color(44, 62, 80));

        headerPanel.add(titleLabel, BorderLayout.WEST);
        add(headerPanel, BorderLayout.NORTH);

        // Table
        String[] columns = {"ID", "Car ID", "Customer ID", "Rental Date", "Return Date", "Status", "Total Cost", "Deposit"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        rentalsTable = new JTable(tableModel);
        rentalsTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        rentalsTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        rentalsTable.getTableHeader().setBackground(new Color(52, 152, 219));
        rentalsTable.getTableHeader().setForeground(Color.WHITE);
        rentalsTable.setRowHeight(30);

        JScrollPane scrollPane = new JScrollPane(rentalsTable);
        add(scrollPane, BorderLayout.CENTER);

        // Buttons Panel
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        buttonsPanel.setBackground(new Color(245, 245, 245));

        JButton newRentalButton = new JButton("New Rental");
        newRentalButton.setBackground(new Color(46, 204, 113));
        newRentalButton.setForeground(Color.WHITE);
        newRentalButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        newRentalButton.addActionListener(e -> showNewRentalDialog());

        JButton returnCarButton = new JButton("Return Car");
        returnCarButton.setBackground(new Color(52, 152, 219));
        returnCarButton.setForeground(Color.WHITE);
        returnCarButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        returnCarButton.addActionListener(e -> showReturnCarDialog());

        JButton refreshButton = new JButton("Refresh");
        refreshButton.setBackground(new Color(149, 165, 166));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        refreshButton.addActionListener(e -> loadRentals());

        buttonsPanel.add(newRentalButton);
        buttonsPanel.add(returnCarButton);
        buttonsPanel.add(refreshButton);

        add(buttonsPanel, BorderLayout.SOUTH);
    }

    private void loadRentals() {
        tableModel.setRowCount(0);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        List<Rental> rentals = rentalDAO.getAllRentals();
        for (Rental rental : rentals) {
            tableModel.addRow(new Object[]{
                    rental.getId(),
                    rental.getCarId(),
                    rental.getCustomerId(),
                    sdf.format(new Date(rental.getRentalDate())),
                    sdf.format(new Date(rental.getReturnDate())),
                    rental.getStatus(),
                    "$" + String.format("%.2f", rental.getTotalCost()),
                    "$" + String.format("%.2f", rental.getDepositAmount())
            });
        }
    }

    private void showNewRentalDialog() {
        JDialog dialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), "New Rental", true);
        dialog.setSize(600, 600);
        dialog.setLocationRelativeTo(this);
        dialog.setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 245, 245));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 0, 5, 0);

        // Car ID
        panel.add(new JLabel("Select Car:"), gbc);
        JComboBox<String> carCombo = new JComboBox<>();
        List<Car> cars = carDAO.getAllCars();
        for (Car car : cars) {
            carCombo.addItem(car.getId() + " - " + car.getBrand() + " " + car.getModel());
        }
        panel.add(carCombo, gbc);

        // Customer ID
        panel.add(new JLabel("Select Customer:"), gbc);
        JComboBox<String> customerCombo = new JComboBox<>();
        List<Customer> customers = customerDAO.getAllCustomers();
        for (Customer customer : customers) {
            customerCombo.addItem(customer.getId() + " - " + customer.getFirstName() + " " + customer.getLastName());
        }
        panel.add(customerCombo, gbc);

        // Rental Date
        panel.add(new JLabel("Rental Date (yyyy-MM-dd):"), gbc);
        JTextField rentalDateField = new JTextField();
        rentalDateField.setText(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        rentalDateField.setPreferredSize(new Dimension(500, 30));
        panel.add(rentalDateField, gbc);

        // Return Date
        panel.add(new JLabel("Return Date (yyyy-MM-dd):"), gbc);
        JTextField returnDateField = new JTextField();
        returnDateField.setPreferredSize(new Dimension(500, 30));
        panel.add(returnDateField, gbc);

        // Total Cost
        panel.add(new JLabel("Total Cost:"), gbc);
        JTextField costField = new JTextField();
        costField.setPreferredSize(new Dimension(500, 30));
        panel.add(costField, gbc);

        // Deposit Amount
        panel.add(new JLabel("Deposit Amount:"), gbc);
        JTextField depositField = new JTextField();
        depositField.setPreferredSize(new Dimension(500, 30));
        panel.add(depositField, gbc);

        // Buttons
        JPanel buttonsPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        JButton saveButton = new JButton("Save");
        saveButton.setBackground(new Color(46, 204, 113));
        saveButton.setForeground(Color.WHITE);

        saveButton.addActionListener(e -> {
            try {
                if (carCombo.getSelectedIndex() < 0 || customerCombo.getSelectedIndex() < 0) {
                    JOptionPane.showMessageDialog(dialog, "الرجاء اختيار سيارة وعميل", "تنبيه", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String carStr = (String) carCombo.getSelectedItem();
                int carId = Integer.parseInt(carStr.split(" - ")[0]);

                String customerStr = (String) customerCombo.getSelectedItem();
                int customerId = Integer.parseInt(customerStr.split(" - ")[0]);

                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                long rentalDate = sdf.parse(rentalDateField.getText().trim()).getTime();
                long returnDate = sdf.parse(returnDateField.getText().trim()).getTime();

                double totalCost = 0;
                try {
                    totalCost = Double.parseDouble(costField.getText().trim());
                } catch (NumberFormatException ex) {
                    totalCost = 0;
                }

                double depositAmount = 0;
                try {
                    depositAmount = Double.parseDouble(depositField.getText().trim());
                } catch (NumberFormatException ex) {
                    depositAmount = 0;
                }

                Rental rental = new Rental();
                rental.setCarId(carId);
                rental.setCustomerId(customerId);
                rental.setRentalDate(rentalDate);
                rental.setReturnDate(returnDate);
                rental.setTotalCost(totalCost);
                rental.setDepositAmount(depositAmount);
                rental.setStatus("active");

                if (rentalDAO.addRental(rental)) {
                    JOptionPane.showMessageDialog(dialog, "تمت إضافة الإيجار بنجاح", "نجاح", JOptionPane.INFORMATION_MESSAGE);
                    loadRentals();
                    dialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(dialog, "فشل في إضافة الإيجار", "خطأ", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "خطأ: " + ex.getMessage(), "خطأ", JOptionPane.ERROR_MESSAGE);
                System.err.println("Rental creation error: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        JButton cancelButton = new JButton("Cancel");
        cancelButton.setBackground(new Color(149, 165, 166));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.addActionListener(e -> dialog.dispose());

        buttonsPanel.add(saveButton);
        buttonsPanel.add(cancelButton);

        gbc.insets = new Insets(20, 0, 0, 0);
        panel.add(buttonsPanel, gbc);

        dialog.add(new JScrollPane(panel));
        dialog.setVisible(true);
    }

    private void showReturnCarDialog() {
        // Check if a rental is selected
        int selectedRow = rentalsTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "الرجاء اختيار إيجار من القائمة", "تنبيه", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Get the selected rental ID
        int rentalId = (Integer) tableModel.getValueAt(selectedRow, 0);

        JDialog dialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), "Return Car", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);
        dialog.setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 245, 245));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 0, 5, 0);

        // Rental ID (read-only)
        panel.add(new JLabel("Rental ID: " + rentalId), gbc);

        // Actual Return Date
        panel.add(new JLabel("Actual Return Date (yyyy-MM-dd HH:mm):"), gbc);
        JTextField returnDateField = new JTextField();
        returnDateField.setText(new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date()));
        returnDateField.setPreferredSize(new Dimension(400, 30));
        panel.add(returnDateField, gbc);

        // Final Amount
        panel.add(new JLabel("Final Amount:"), gbc);
        JTextField finalAmountField = new JTextField();
        finalAmountField.setPreferredSize(new Dimension(400, 30));
        panel.add(finalAmountField, gbc);

        // Notes
        panel.add(new JLabel("Notes:"), gbc);
        JTextArea notesArea = new JTextArea(4, 40);
        notesArea.setLineWrap(true);
        notesArea.setWrapStyleWord(true);
        JScrollPane notesScroll = new JScrollPane(notesArea);
        notesScroll.setPreferredSize(new Dimension(400, 80));
        panel.add(notesScroll, gbc);

        // Buttons
        JPanel buttonsPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        JButton confirmButton = new JButton("Confirm Return");
        confirmButton.setBackground(new Color(46, 204, 113));
        confirmButton.setForeground(Color.WHITE);

        confirmButton.addActionListener(e -> {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                long actualReturnDate = sdf.parse(returnDateField.getText().trim()).getTime();

                double finalAmount = 0;
                try {
                    finalAmount = Double.parseDouble(finalAmountField.getText().trim());
                } catch (NumberFormatException ex) {
                    finalAmount = 0;
                }

                String notes = notesArea.getText().trim();

                // Update rental status to completed
                Rental rental = new Rental();
                rental.setId(rentalId);
                rental.setActualReturnDate(actualReturnDate);
                rental.setFinalAmount(finalAmount);
                rental.setNotes(notes);
                rental.setStatus("completed");

                if (rentalDAO.updateRental(rental)) {
                    JOptionPane.showMessageDialog(dialog, "تمت معالجة إرجاع السيارة بنجاح", "نجاح", JOptionPane.INFORMATION_MESSAGE);
                    loadRentals();
                    dialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(dialog, "فشل في معالجة إرجاع السيارة", "خطأ", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "خطأ: " + ex.getMessage(), "خطأ", JOptionPane.ERROR_MESSAGE);
                System.err.println("Return car error: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        JButton cancelButton = new JButton("Cancel");
        cancelButton.setBackground(new Color(149, 165, 166));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.addActionListener(e -> dialog.dispose());

        buttonsPanel.add(confirmButton);
        buttonsPanel.add(cancelButton);

        gbc.insets = new Insets(20, 0, 0, 0);
        panel.add(buttonsPanel, gbc);

        dialog.add(new JScrollPane(panel));
        dialog.setVisible(true);
    }
}
