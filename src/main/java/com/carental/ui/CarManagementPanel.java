package com.carental.ui;

import com.carental.dao.CarDAO;
import com.carental.models.Car;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class CarManagementPanel extends JPanel {
    private CarDAO carDAO;
    private JTable carsTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton addButton, editButton, deleteButton, viewButton;
    private Car selectedCar;

    public CarManagementPanel() {
        carDAO = new CarDAO();
        setBackground(new Color(245, 245, 245));
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        createUI();
        loadCars();
    }

    private void createUI() {
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(245, 245, 245));

        JLabel titleLabel = new JLabel("Car Management");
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
                searchCars();
            }
        });

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);

        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(searchPanel, BorderLayout.CENTER);

        add(headerPanel, BorderLayout.NORTH);

        // Table
        String[] columns = {"ID", "License Plate", "Brand", "Model", "Year", "Type", "Daily Rate", "Status", "Seats", "Fuel"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        carsTable = new JTable(tableModel);
        carsTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        carsTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        carsTable.getTableHeader().setBackground(new Color(52, 152, 219));
        carsTable.getTableHeader().setForeground(Color.WHITE);
        carsTable.setRowHeight(30);
        carsTable.setSelectionBackground(new Color(52, 152, 219));
        carsTable.setSelectionForeground(Color.WHITE);
        carsTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = carsTable.getSelectedRow();
                if (row >= 0) {
                    selectedCar = carDAO.getCarById((int) tableModel.getValueAt(row, 0));
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(carsTable);
        scrollPane.setBackground(Color.WHITE);
        add(scrollPane, BorderLayout.CENTER);

        // Buttons Panel
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        buttonsPanel.setBackground(new Color(245, 245, 245));

        addButton = createButton("Add Car", new Color(46, 204, 113), e -> showAddCarDialog());
        editButton = createButton("Edit", new Color(241, 196, 15), e -> showEditCarDialog());
        viewButton = createButton("View Details", new Color(52, 152, 219), e -> showViewCarDialog());
        deleteButton = createButton("Delete", new Color(231, 76, 60), e -> deleteCar());

        buttonsPanel.add(addButton);
        buttonsPanel.add(viewButton);
        buttonsPanel.add(editButton);
        buttonsPanel.add(deleteButton);

        add(buttonsPanel, BorderLayout.SOUTH);
    }

    private JButton createButton(String text, Color color, ActionListener listener) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setPreferredSize(new Dimension(120, 35));
        button.addActionListener(listener);
        button.addMouseListener(new MouseAdapter() {
            private Color originalColor = color;

            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(color.darker());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(originalColor);
            }
        });
        return button;
    }

    private void loadCars() {
        tableModel.setRowCount(0);
        List<Car> cars = carDAO.getAllCars();
        for (Car car : cars) {
            tableModel.addRow(new Object[]{
                    car.getId(),
                    car.getLicensePlate(),
                    car.getBrand(),
                    car.getModel(),
                    car.getYear(),
                    car.getCarType(),
                    "$" + car.getDailyRate(),
                    car.getStatus(),
                    car.getSeatingCapacity(),
                    car.getFuelType()
            });
        }
    }

    private void searchCars() {
        String search = searchField.getText().trim();
        tableModel.setRowCount(0);
        List<Car> cars;
        if (search.isEmpty()) {
            cars = carDAO.getAllCars();
        } else {
            cars = carDAO.searchCars(search);
        }
        for (Car car : cars) {
            tableModel.addRow(new Object[]{
                    car.getId(),
                    car.getLicensePlate(),
                    car.getBrand(),
                    car.getModel(),
                    car.getYear(),
                    car.getCarType(),
                    "$" + car.getDailyRate(),
                    car.getStatus(),
                    car.getSeatingCapacity(),
                    car.getFuelType()
            });
        }
    }

    private void showAddCarDialog() {
        JDialog dialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), "Add New Car", true);
        dialog.setSize(500, 700);
        dialog.setLocationRelativeTo(this);
        dialog.setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 245, 245));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 0, 5, 0);

        JTextField licensePlateField = new JTextField();
        addFormField(panel, gbc, "License Plate:", licensePlateField);
        
        JTextField brandField = new JTextField();
        addFormField(panel, gbc, "Brand:", brandField);
        
        JTextField modelField = new JTextField();
        addFormField(panel, gbc, "Model:", modelField);
        
        JTextField yearField = new JTextField();
        addFormField(panel, gbc, "Year:", yearField);
        
        JTextField colorField = new JTextField();
        addFormField(panel, gbc, "Color:", colorField);
        
        String[] types = {"Sedan", "SUV", "Coupe", "Hatchback", "Truck", "Van"};
        JComboBox<String> typeCombo = new JComboBox<>(types);
        addFormField(panel, gbc, "Car Type:", typeCombo);
        
        JTextField rateField = new JTextField();
        addFormField(panel, gbc, "Daily Rate ($):", rateField);
        
        String[] fuels = {"Petrol", "Diesel", "Hybrid", "Electric"};
        JComboBox<String> fuelCombo = new JComboBox<>(fuels);
        addFormField(panel, gbc, "Fuel Type:", fuelCombo);
        
        JTextField mileageField = new JTextField();
        addFormField(panel, gbc, "Mileage:", mileageField);
        
        String[] trans = {"Automatic", "Manual"};
        JComboBox<String> transCombo = new JComboBox<>(trans);
        addFormField(panel, gbc, "Transmission:", transCombo);
        
        JTextField seatsField = new JTextField();
        addFormField(panel, gbc, "Seating Capacity:", seatsField);

        // Buttons
        JPanel buttonsPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        JButton saveButton = new JButton("Save");
        saveButton.setBackground(new Color(46, 204, 113));
        saveButton.setForeground(Color.WHITE);
        saveButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        saveButton.addActionListener(e -> {
            try {
                String licensePlate = licensePlateField.getText().trim();
                String brand = brandField.getText().trim();
                String model = modelField.getText().trim();
                String color = colorField.getText().trim();
                String carType = typeCombo.getSelectedItem().toString();
                String fuelType = fuelCombo.getSelectedItem().toString();
                String transmission = transCombo.getSelectedItem().toString();
                
                int year = 2024;
                double dailyRate = 50;
                int mileage = 0;
                int seatingCapacity = 5;
                
                try { year = Integer.parseInt(yearField.getText().trim()); } catch (Exception ex) { }
                try { dailyRate = Double.parseDouble(rateField.getText().trim()); } catch (Exception ex) { }
                try { mileage = Integer.parseInt(mileageField.getText().trim()); } catch (Exception ex) { }
                try { seatingCapacity = Integer.parseInt(seatsField.getText().trim()); } catch (Exception ex) { }
                
                if (licensePlate.isEmpty() || brand.isEmpty() || model.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "الرجاء ملء جميع الحقول المطلوبة\nPlease fill all required fields", "تنبيه", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                Car car = new Car(licensePlate, brand, model, year, color, carType, dailyRate, fuelType, mileage, transmission, seatingCapacity);
                
                if (carDAO.addCar(car)) {
                    JOptionPane.showMessageDialog(dialog, "تمت إضافة السيارة بنجاح\nCar added successfully", "نجاح", JOptionPane.INFORMATION_MESSAGE);
                    loadCars();
                    dialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(dialog, "فشل الحفظ - قد تكون لوحة الترخيص موجودة بالفعل\nFailed to save - License plate may already exist", "خطأ", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "خطأ: " + ex.getMessage(), "خطأ", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        });

        JButton cancelButton = new JButton("Cancel");
        cancelButton.setBackground(new Color(149, 165, 166));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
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

        gbc.gridwidth = GridBagConstraints.REMAINDER;
        if (field instanceof JTextField) {
            ((JTextField) field).setPreferredSize(new Dimension(300, 30));
        } else if (field instanceof JComboBox) {
            ((JComboBox<?>) field).setPreferredSize(new Dimension(300, 30));
        }
        panel.add(field, gbc);
    }

    private void showEditCarDialog() {
        if (selectedCar == null) {
            JOptionPane.showMessageDialog(this, "Please select a car to edit");
            return;
        }
        // Similar to add dialog but with pre-filled values
        JOptionPane.showMessageDialog(this, "Edit functionality - " + selectedCar.toString());
    }

    private void showViewCarDialog() {
        if (selectedCar == null) {
            JOptionPane.showMessageDialog(this, "Please select a car to view");
            return;
        }

        JDialog dialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), "Car Details", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);
        dialog.setResizable(false);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(245, 245, 245));
        panel.setLayout(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 0, 10, 0);

        addDetailLine(panel, gbc, "License Plate:", selectedCar.getLicensePlate());
        addDetailLine(panel, gbc, "Brand:", selectedCar.getBrand());
        addDetailLine(panel, gbc, "Model:", selectedCar.getModel());
        addDetailLine(panel, gbc, "Year:", String.valueOf(selectedCar.getYear()));
        addDetailLine(panel, gbc, "Color:", selectedCar.getColor());
        addDetailLine(panel, gbc, "Car Type:", selectedCar.getCarType());
        addDetailLine(panel, gbc, "Daily Rate:", "$" + selectedCar.getDailyRate());
        addDetailLine(panel, gbc, "Status:", selectedCar.getStatus());
        addDetailLine(panel, gbc, "Fuel Type:", selectedCar.getFuelType());
        addDetailLine(panel, gbc, "Transmission:", selectedCar.getTransmission());
        addDetailLine(panel, gbc, "Seating Capacity:", String.valueOf(selectedCar.getSeatingCapacity()));
        addDetailLine(panel, gbc, "Mileage:", String.valueOf(selectedCar.getMileage()));

        dialog.add(new JScrollPane(panel));
        dialog.setVisible(true);
    }

    private void addDetailLine(JPanel panel, GridBagConstraints gbc, String label, String value) {
        JLabel jLabel = new JLabel(label);
        jLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        gbc.gridwidth = 1;
        panel.add(jLabel, gbc);

        JLabel jValue = new JLabel(value);
        jValue.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        panel.add(jValue, gbc);
    }

    private void deleteCar() {
        if (selectedCar == null) {
            JOptionPane.showMessageDialog(this, "Please select a car to delete");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this car?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (carDAO.deleteCar(selectedCar.getId())) {
                JOptionPane.showMessageDialog(this, "Car deleted successfully");
                loadCars();
                selectedCar = null;
            }
        }
    }
}
