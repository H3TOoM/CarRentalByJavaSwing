package com.carental.ui;

import com.carental.dao.CustomerDAO;
import com.carental.models.Customer;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class CustomerManagementPanel extends JPanel {
    private CustomerDAO customerDAO;
    private JTable customersTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;

    public CustomerManagementPanel() {
        customerDAO = new CustomerDAO();
        setBackground(new Color(245, 245, 245));
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        createUI();
        loadCustomers();
    }

    private void createUI() {
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(245, 245, 245));

        JLabel titleLabel = new JLabel("Customer Management");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(new Color(44, 62, 80));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        searchPanel.setBackground(new Color(245, 245, 245));

        JLabel searchLabel = new JLabel("Search:");
        searchField = new JTextField(20);
        searchField.setPreferredSize(new Dimension(250, 35));
        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                searchCustomers();
            }
        });

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);

        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(searchPanel, BorderLayout.CENTER);

        add(headerPanel, BorderLayout.NORTH);

        // Table
        String[] columns = {"ID", "First Name", "Last Name", "Email", "Phone", "Address", "License", "Age", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        customersTable = new JTable(tableModel);
        customersTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        customersTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        customersTable.getTableHeader().setBackground(new Color(52, 152, 219));
        customersTable.getTableHeader().setForeground(Color.WHITE);
        customersTable.setRowHeight(30);
        customersTable.setSelectionBackground(new Color(52, 152, 219));

        JScrollPane scrollPane = new JScrollPane(customersTable);
        add(scrollPane, BorderLayout.CENTER);

        // Buttons Panel
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        buttonsPanel.setBackground(new Color(245, 245, 245));

        JButton addButton = new JButton("Add Customer");
        addButton.setBackground(new Color(46, 204, 113));
        addButton.setForeground(Color.WHITE);
        addButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        addButton.addActionListener(e -> showAddCustomerDialog());

        JButton deleteButton = new JButton("Delete");
        deleteButton.setBackground(new Color(231, 76, 60));
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFont(new Font("Segoe UI", Font.BOLD, 12));

        buttonsPanel.add(addButton);
        buttonsPanel.add(deleteButton);

        add(buttonsPanel, BorderLayout.SOUTH);
    }

    private void loadCustomers() {
        tableModel.setRowCount(0);
        List<Customer> customers = customerDAO.getAllCustomers();
        for (Customer customer : customers) {
            tableModel.addRow(new Object[]{
                    customer.getId(),
                    customer.getFirstName(),
                    customer.getLastName(),
                    customer.getEmail(),
                    customer.getPhone(),
                    customer.getAddress(),
                    customer.getLicenseNumber(),
                    customer.getAge(),
                    customer.getStatus()
            });
        }
    }

    private void searchCustomers() {
        String search = searchField.getText().trim();
        tableModel.setRowCount(0);
        List<Customer> customers;
        if (search.isEmpty()) {
            customers = customerDAO.getAllCustomers();
        } else {
            customers = customerDAO.searchCustomers(search);
        }
        for (Customer customer : customers) {
            tableModel.addRow(new Object[]{
                    customer.getId(),
                    customer.getFirstName(),
                    customer.getLastName(),
                    customer.getEmail(),
                    customer.getPhone(),
                    customer.getAddress(),
                    customer.getLicenseNumber(),
                    customer.getAge(),
                    customer.getStatus()
            });
        }
    }

    private void showAddCustomerDialog() {
        JDialog dialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), "Add New Customer", true);
        dialog.setSize(500, 600);
        dialog.setLocationRelativeTo(this);
        dialog.setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 245, 245));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 0, 5, 0);

        JTextField firstNameField = new JTextField();
        JTextField lastNameField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField addressField = new JTextField();
        JTextField licenseField = new JTextField();
        JTextField ageField = new JTextField();

        addFormField(panel, gbc, "First Name:", firstNameField);
        addFormField(panel, gbc, "Last Name:", lastNameField);
        addFormField(panel, gbc, "Email:", emailField);
        addFormField(panel, gbc, "Phone:", phoneField);
        addFormField(panel, gbc, "Address:", addressField);
        addFormField(panel, gbc, "License Number:", licenseField);
        addFormField(panel, gbc, "Age:", ageField);

        // Buttons
        JPanel buttonsPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        JButton saveButton = new JButton("Save");
        saveButton.setBackground(new Color(46, 204, 113));
        saveButton.setForeground(Color.WHITE);

        // Add action listener to Save button
        saveButton.addActionListener(e -> {
            try {
                String firstName = firstNameField.getText().trim();
                String lastName = lastNameField.getText().trim();
                String email = emailField.getText().trim();
                String phone = phoneField.getText().trim();
                String address = addressField.getText().trim();
                String licenseNumber = licenseField.getText().trim();
                String ageText = ageField.getText().trim();

                if (firstName.isEmpty() || lastName.isEmpty() || phone.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "الرجاء ملء جميع الحقول المطلوبة", "تنبيه", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int age = 0;
                try {
                    age = Integer.parseInt(ageText);
                } catch (NumberFormatException ex) {
                    age = 0;
                }

                Customer customer = new Customer();
                customer.setFirstName(firstName);
                customer.setLastName(lastName);
                customer.setEmail(email);
                customer.setPhone(phone);
                customer.setAddress(address);
                customer.setLicenseNumber(licenseNumber);
                customer.setAge(age);

                if (customerDAO.addCustomer(customer)) {
                    JOptionPane.showMessageDialog(dialog, "تمت إضافة العميل بنجاح", "نجاح", JOptionPane.INFORMATION_MESSAGE);
                    loadCustomers();
                    dialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(dialog, "فشل في إضافة العميل", "خطأ", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "خطأ: " + ex.getMessage(), "خطأ", JOptionPane.ERROR_MESSAGE);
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

    private void addFormField(JPanel panel, GridBagConstraints gbc, String label, Component field) {
        JLabel jLabel = new JLabel(label);
        jLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        gbc.gridwidth = 1;
        panel.add(jLabel, gbc);

        if (field instanceof JTextField) {
            ((JTextField) field).setPreferredSize(new Dimension(300, 30));
        }
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        panel.add(field, gbc);
    }
}
