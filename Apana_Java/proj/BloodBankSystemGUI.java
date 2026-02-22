package Apana_Java.proj;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.*;

public class BloodBankSystemGUI {
    // Database connection details
    static final String DB_URL = "jdbc:mysql://localhost:3306/blood_bank";
    static final String DB_USERNAME = "root";
    static final String DB_PASSWORD = "password";

    public static void main(String[] args) {
        SwingUtilities.invokeLater(BloodBankSystemGUI::new);
    }

    public BloodBankSystemGUI() {
        // Create the main frame
        JFrame frame = new JFrame("Blood Bank Donation System");
        frame.setSize(800, 600); // Set the size of the main window
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Main menu panel with options
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());

        JButton registerDonorButton = new JButton("Register as Donor");
        JButton searchDonorButton = new JButton("Search for Donor");

        // Button actions
        registerDonorButton.addActionListener(e -> showDonorRegistrationForm());
        searchDonorButton.addActionListener(e -> showDonorSearchForm());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 10, 20, 10);

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(registerDonorButton, gbc);

        gbc.gridy = 1;
        panel.add(searchDonorButton, gbc);

        // Add the panel to the frame
        frame.add(panel, BorderLayout.CENTER);
        frame.setLocationRelativeTo(null); // Center the window
        frame.setVisible(true);
    }

    private void showDonorRegistrationForm() {
        // Registration form frame
        JFrame registerFrame = new JFrame("Donor Registration");
        registerFrame.setSize(500, 400); // Adjust size for a better look
        registerFrame.setLayout(new BorderLayout());
        registerFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField(20);

        JLabel bloodGroupLabel = new JLabel("Blood Group:");
        JTextField bloodGroupField = new JTextField(10);

        JLabel locationLabel = new JLabel("Location:");
        JTextField locationField = new JTextField(20);

        JLabel contactLabel = new JLabel("Contact Info:");
        JTextField contactField = new JTextField(15);

        JLabel availabilityLabel = new JLabel("Availability:");
        JTextField availabilityField = new JTextField(10);

        JButton submitButton = new JButton("Register");

        submitButton.addActionListener(e -> {
            String name = nameField.getText();
            String bloodGroup = bloodGroupField.getText();
            String location = locationField.getText();
            String contact = contactField.getText();
            String availability = availabilityField.getText();

            if (registerDonor(name, bloodGroup, location, contact, availability)) {
                JOptionPane.showMessageDialog(registerFrame, "Donor registered successfully!");
            } else {
                JOptionPane.showMessageDialog(registerFrame, "Failed to register donor.");
            }
        });

        // Add components to the panel
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(nameLabel, gbc);
        gbc.gridx = 1;
        panel.add(nameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(bloodGroupLabel, gbc);
        gbc.gridx = 1;
        panel.add(bloodGroupField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(locationLabel, gbc);
        gbc.gridx = 1;
        panel.add(locationField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(contactLabel, gbc);
        gbc.gridx = 1;
        panel.add(contactField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(availabilityLabel, gbc);
        gbc.gridx = 1;
        panel.add(availabilityField, gbc);

        gbc.gridx = 1;
        gbc.gridy = 5;
        panel.add(submitButton, gbc);

        registerFrame.add(panel, BorderLayout.CENTER);
        registerFrame.setLocationRelativeTo(null); // Center the window
        registerFrame.setVisible(true);
    }

    private void showDonorSearchForm() {
        // Search form frame
        JFrame searchFrame = new JFrame("Search Donor");
        searchFrame.setSize(800, 500); // Adjust size for a better look
        searchFrame.setLayout(new BorderLayout());
        searchFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel inputPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel bloodGroupLabel = new JLabel("Blood Group:");
        JTextField bloodGroupField = new JTextField(10);

        JLabel locationLabel = new JLabel("Location:");
        JTextField locationField = new JTextField(10);

        JButton searchButton = new JButton("Search");

        JTable resultTable = new JTable();
        JScrollPane scrollPane = new JScrollPane(resultTable);

        searchButton.addActionListener(e -> {
            String bloodGroup = bloodGroupField.getText();
            String location = locationField.getText();
            ResultSet rs = searchDonors(bloodGroup, location);
            resultTable.setModel(buildTableModel(rs));
        });

        // Add components to the input panel
        gbc.gridx = 0;
        gbc.gridy = 0;
        inputPanel.add(bloodGroupLabel, gbc);
        gbc.gridx = 1;
        inputPanel.add(bloodGroupField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        inputPanel.add(locationLabel, gbc);
        gbc.gridx = 1;
        inputPanel.add(locationField, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        inputPanel.add(searchButton, gbc);

        searchFrame.add(inputPanel, BorderLayout.NORTH);
        searchFrame.add(scrollPane, BorderLayout.CENTER);
        searchFrame.setLocationRelativeTo(null); // Center the window
        searchFrame.setVisible(true);
    }

    private boolean registerDonor(String name, String bloodGroup, String location, String contact, String availability) {
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD)) {
            String sql = "INSERT INTO donors (name, blood_group, location, contact_info, availability_status) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, name);
            stmt.setString(2, bloodGroup);
            stmt.setString(3, location);
            stmt.setString(4, contact);
            stmt.setString(5, availability);

            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private ResultSet searchDonors(String bloodGroup, String location) {
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD)) {
            String sql = "SELECT name, blood_group, location, contact_info, availability_status FROM donors WHERE blood_group = ? AND location LIKE ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, bloodGroup);
            stmt.setString(2, "%" + location + "%");
            return stmt.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    private TableModel buildTableModel(ResultSet rs) {
        try {
            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            Vector<String> columnNames = new Vector<>();
            for (int column = 1; column <= columnCount; column++) {
                columnNames.add(metaData.getColumnName(column));
            }

            Vector<Vector<Object>> data = new Vector<>();
            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                for (int columnIndex = 1; columnIndex <= columnCount; columnIndex++) {
                    row.add(rs.getObject(columnIndex));
                }
                data.add(row);
            }

            return new DefaultTableModel(data, columnNames);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}


