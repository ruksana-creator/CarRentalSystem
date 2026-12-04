
package one;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class CustomerGUI extends JFrame {

    JTextField nameField, phoneField, emailField, searchField;
    JTable table;
    DefaultTableModel model;

    Color navy = new Color(20, 30, 55);
    Color blue = new Color(52, 120, 246);
    Color background = new Color(240, 244, 250);

    CustomerGUI() {

        setTitle("Customer Management");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // SIDEBAR
        JPanel sidebar = new JPanel();
        sidebar.setBackground(navy);
        sidebar.setPreferredSize(new Dimension(210, 700));
        sidebar.setLayout(new GridLayout(10, 1, 5, 5));

        JLabel logo = new JLabel("  CAR RENTAL", JLabel.CENTER);
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 20));
        sidebar.add(logo);

        addMenu(sidebar, "Dashboard");
        addMenu(sidebar, "Inventory");
        addMenu(sidebar, "Customers");
        addMenu(sidebar, "Bookings");
        addMenu(sidebar, "Returns");
        addMenu(sidebar, "Close");

        add(sidebar, BorderLayout.WEST);

        // MAIN PANEL
        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBackground(background);
        main.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        // HEADER
        JLabel heading = new JLabel("CUSTOMER MANAGEMENT");
        heading.setFont(new Font("Arial", Font.BOLD, 26));
        heading.setForeground(navy);

        JLabel subtitle = new JLabel("Manage customer details and records");
        subtitle.setForeground(Color.GRAY);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));

        JPanel header = new JPanel(new GridLayout(2, 1, 5, 5));
        header.setBackground(background);
        header.add(heading);
        header.add(subtitle);

        main.add(header, BorderLayout.NORTH);

        // FORM
        JPanel form = new JPanel(new GridLayout(2, 3, 15, 10));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createTitledBorder("Customer Details"));

        nameField = new JTextField();
        phoneField = new JTextField();
        emailField = new JTextField();

        form.add(createField("Customer Name", nameField));
        form.add(createField("Phone Number", phoneField));
        form.add(createField("Email Address", emailField));

        JButton addButton = createButton("Add Customer", new Color(39, 174, 96));
        JButton viewButton = createButton("View Customers", blue);
        JButton clearButton = createButton("Clear Fields", new Color(120, 130, 145));

        form.add(addButton);
        form.add(viewButton);
        form.add(clearButton);

        // TABLE
        model = new DefaultTableModel(
            new String[]{"Customer ID", "Name", "Phone", "Email"}, 0
        );

        table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.getTableHeader().setBackground(navy);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createTitledBorder("Customer Records"));

        JPanel center = new JPanel(new BorderLayout(15, 15));
        center.setBackground(background);
        center.add(form, BorderLayout.NORTH);
        center.add(scroll, BorderLayout.CENTER);

        // BOTTOM SEARCH PANEL
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 10));
        bottom.setBackground(Color.WHITE);
        bottom.setBorder(BorderFactory.createTitledBorder("Search and Update"));

        searchField = new JTextField(10);

        JButton searchButton = createButton("Search", blue);
        JButton updateButton = createButton("Update Customer", new Color(230, 145, 35));

        bottom.add(new JLabel("Customer ID:"));
        bottom.add(searchField);
        bottom.add(searchButton);
        bottom.add(updateButton);

        center.add(bottom, BorderLayout.SOUTH);

        main.add(center, BorderLayout.CENTER);
        add(main, BorderLayout.CENTER);

        // BUTTON ACTIONS
        addButton.addActionListener(e -> addCustomer());
        viewButton.addActionListener(e -> loadCustomers());

        clearButton.addActionListener(e -> {
            nameField.setText("");
            phoneField.setText("");
            emailField.setText("");
            searchField.setText("");
        });

        searchButton.addActionListener(e -> searchCustomer());
        updateButton.addActionListener(e -> updateCustomer());

        loadCustomers();
        setVisible(true);
    }

    JPanel createField(String label, JTextField field) {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBackground(Color.WHITE);

        JLabel title = new JLabel(label);
        title.setFont(new Font("Arial", Font.BOLD, 13));

        panel.add(title, BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);

        return panel;
    }

    JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        return button;
    }

    void addMenu(JPanel sidebar, String text) {
        JButton button = new JButton(text);
        button.setBackground(navy);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 14));

        button.addActionListener(e -> {
            switch (text) {
                case "Dashboard":
                    new Dashboard();
                    dispose();
                    break;
                case "Inventory":
                    new VehicleGUI();
                    dispose();
                    break;
                case "Customers":
                    loadCustomers();
                    break;
                case "Bookings":
                    new BookingGUI();
                    dispose();
                    break;
                case "Returns":
                    new ReturnGUI();
                    dispose();
                    break;
                case "Close":
                    dispose();
                    break;
            }
        });

        sidebar.add(button);
    }

    void addCustomer() {
        try {
            if (nameField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter customer name!");
                return;
            }

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO customer(name, phone, email) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, nameField.getText().trim());
            ps.setString(2, phoneField.getText().trim());
            ps.setString(3, emailField.getText().trim());

            ps.executeUpdate();
            con.close();

            JOptionPane.showMessageDialog(this, "Customer Added Successfully!");

            nameField.setText("");
            phoneField.setText("");
            emailField.setText("");

            loadCustomers();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    void loadCustomers() {
        try {
            model.setRowCount(0);

            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM customer");

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("customer_id"),
                    rs.getString("name"),
                    rs.getString("phone"),
                    rs.getString("email")
                });
            }

            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    void searchCustomer() {
        try {
            int id = Integer.parseInt(searchField.getText().trim());

            model.setRowCount(0);

            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM customer WHERE customer_id=?"
            );

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("customer_id"),
                    rs.getString("name"),
                    rs.getString("phone"),
                    rs.getString("email")
                });

                nameField.setText(rs.getString("name"));
                phoneField.setText(rs.getString("phone"));
                emailField.setText(rs.getString("email"));

            } else {
                JOptionPane.showMessageDialog(this, "Customer Not Found!");
            }

            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Enter a valid Customer ID!");
        }
    }

    void updateCustomer() {
        try {
            int id = Integer.parseInt(searchField.getText().trim());

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE customer SET name=?, phone=?, email=? WHERE customer_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, nameField.getText().trim());
            ps.setString(2, phoneField.getText().trim());
            ps.setString(3, emailField.getText().trim());
            ps.setInt(4, id);

            int result = ps.executeUpdate();
            con.close();

            if (result > 0) {
                JOptionPane.showMessageDialog(this, "Customer Updated Successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Customer Not Found!");
            }

            loadCustomers();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Enter a valid Customer ID!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CustomerGUI());
    }
}
