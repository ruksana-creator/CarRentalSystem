
package one;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.sql.*;

public class VehicleGUI extends JFrame {

    JTextField nameField, modelField, priceField, searchField;
    JTable table;
    DefaultTableModel tableModel;

    JLabel totalLabel, availableLabel, bookedLabel;

    Color navy = new Color(25, 35, 60);
    Color background = new Color(242, 246, 253);
    Color blue = new Color(55, 115, 220);
    Color green = new Color(25, 160, 125);
    Color orange = new Color(235, 145, 45);

    VehicleGUI() {

        setTitle("Inventory Management");
        setSize(1150, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // SIDEBAR
        JPanel sidebar = new JPanel();
        sidebar.setBackground(navy);
        sidebar.setPreferredSize(new Dimension(210, 750));
        sidebar.setLayout(new GridLayout(8, 1, 5, 10));
        sidebar.setBorder(BorderFactory.createEmptyBorder(25, 12, 25, 12));

        JLabel logo = new JLabel("  CAR RENTAL");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 21));
        sidebar.add(logo);

        addMenu(sidebar, "Inventory");
        addMenu(sidebar, "Add Vehicle");
        addMenu(sidebar, "View Vehicles");
        addMenu(sidebar, "Available Vehicles");
        addMenu(sidebar, "Search Vehicle");
        addMenu(sidebar, "Dashboard");
        addMenu(sidebar, "Close");

        add(sidebar, BorderLayout.WEST);

        // MAIN PANEL
        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBackground(background);
        main.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(background);

        JPanel heading = new JPanel(new GridLayout(2, 1, 5, 5));
        heading.setBackground(background);

        JLabel title = new JLabel("INVENTORY MANAGEMENT");
        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(navy);

        JLabel subtitle = new JLabel(
                "Manage your vehicle inventory in one place");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);

        heading.add(title);
        heading.add(subtitle);

        header.add(heading, BorderLayout.WEST);
        main.add(header, BorderLayout.NORTH);

        // CENTER
        JPanel center = new JPanel(new BorderLayout(15, 18));
        center.setBackground(background);

        // SUMMARY CARDS
        JPanel cards = new JPanel(new GridLayout(1, 3, 15, 15));
        cards.setBackground(background);

        totalLabel = new JLabel("0");
        availableLabel = new JLabel("0");
        bookedLabel = new JLabel("0");

        cards.add(createCard("TOTAL VEHICLES", totalLabel, blue));
        cards.add(createCard("AVAILABLE", availableLabel, green));
        cards.add(createCard("BOOKED", bookedLabel, orange));

        center.add(cards, BorderLayout.NORTH);

        // ADD VEHICLE FORM
        JPanel form = new JPanel(new GridLayout(2, 4, 12, 10));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("  Add New Vehicle  "),
                BorderFactory.createEmptyBorder(12, 15, 15, 15)));

        nameField = new JTextField();
        modelField = new JTextField();
        priceField = new JTextField();

        form.add(createLabel("Vehicle Name"));
        form.add(createLabel("Model"));
        form.add(createLabel("Price Per Day"));
        form.add(new JLabel(""));

        form.add(nameField);
        form.add(modelField);
        form.add(priceField);

        JButton addButton = createButton("ADD VEHICLE", green);
        form.add(addButton);

        addButton.addActionListener(e -> addVehicle());

        // TABLE
        JPanel tablePanel = new JPanel(new BorderLayout(10, 10));
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createTitledBorder(
                "  Vehicle Inventory  "));

        tableModel = new DefaultTableModel(
                new String[]{"ID", "Vehicle Name", "Model",
                        "Price / Day", "Status"}, 0) {

            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(32);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setSelectionBackground(new Color(210, 225, 250));
        table.setGridColor(new Color(225, 230, 240));

        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 14));
        table.getTableHeader().setBackground(navy);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setPreferredSize(new Dimension(100, 35));

        DefaultTableCellRenderer renderer =
                new DefaultTableCellRenderer();

        renderer.setHorizontalAlignment(JLabel.CENTER);

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i)
                    .setCellRenderer(renderer);
        }

        tablePanel.add(new JScrollPane(table), BorderLayout.CENTER);

        // SEARCH AND ACTIONS
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 12));
        bottom.setBackground(background);

        searchField = new JTextField(8);

        JButton searchButton = createButton("SEARCH", blue);
        JButton deleteButton = createButton("DELETE", new Color(210, 65, 65));
        JButton viewButton = createButton("VIEW ALL", navy);
        JButton availableButton = createButton("AVAILABLE", green);

        bottom.add(new JLabel("Vehicle ID:"));
        bottom.add(searchField);
        bottom.add(searchButton);
        bottom.add(deleteButton);
        bottom.add(viewButton);
        bottom.add(availableButton);

        searchButton.addActionListener(e -> searchVehicle());
        deleteButton.addActionListener(e -> deleteVehicle());
        viewButton.addActionListener(e -> loadVehicles(""));
        availableButton.addActionListener(
                e -> loadVehicles("Available"));

        tablePanel.add(bottom, BorderLayout.SOUTH);

        // CENTER LAYOUT
        JPanel content = new JPanel(new BorderLayout(15, 18));
        content.setBackground(background);
        content.add(form, BorderLayout.NORTH);
        content.add(tablePanel, BorderLayout.CENTER);

        center.add(content, BorderLayout.CENTER);

        main.add(center, BorderLayout.CENTER);

        add(main, BorderLayout.CENTER);

        loadVehicles("");
        updateCounts();

        setVisible(true);
    }

    // SIDEBAR MENU
    void addMenu(JPanel panel, String name) {

        JButton button = new JButton(name);
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(40, 55, 85));
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addActionListener(e -> {

            if (name.equals("Add Vehicle")) {
                nameField.requestFocus();

            } else if (name.equals("View Vehicles")
                    || name.equals("Inventory")) {
                loadVehicles("");

            } else if (name.equals("Available Vehicles")) {
                loadVehicles("Available");

            } else if (name.equals("Search Vehicle")) {
                searchField.requestFocus();

            } else if (name.equals("Dashboard")) {
                dispose();
                new Dashboard();

            } else if (name.equals("Close")) {
                dispose();
            }
        });

        panel.add(button);
    }

    // SUMMARY CARD
    JPanel createCard(String title, JLabel value, Color color) {

        JPanel card = new JPanel(new GridLayout(2, 1, 5, 5));
        card.setBackground(color);
        card.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 10));

        JLabel heading = new JLabel(title);
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Arial", Font.BOLD, 15));

        value.setForeground(Color.WHITE);
        value.setFont(new Font("Arial", Font.BOLD, 30));

        card.add(heading);
        card.add(value);

        return card;
    }

    JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        label.setForeground(navy);
        return label;
    }

    JButton createButton(String text, Color color) {

        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // ADD VEHICLE
    void addVehicle() {

        if (nameField.getText().trim().isEmpty()
                || modelField.getText().trim().isEmpty()
                || priceField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please fill all vehicle details!");
            return;
        }

        try {
            double price = Double.parseDouble(priceField.getText());

            if (price <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Enter a valid price!");
                return;
            }

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO vehicle(name, model, price) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, nameField.getText().trim());
            ps.setString(2, modelField.getText().trim());
            ps.setDouble(3, price);

            ps.executeUpdate();
            con.close();

            JOptionPane.showMessageDialog(this,
                    "Vehicle Added Successfully!");

            nameField.setText("");
            modelField.setText("");
            priceField.setText("");

            loadVehicles("");
            updateCounts();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Enter a valid price!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage());
        }
    }

    // VIEW VEHICLES
    void loadVehicles(String status) {

        try {
            tableModel.setRowCount(0);

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM vehicle";

            if (!status.isEmpty()) {
                sql += " WHERE status=?";
            }

            PreparedStatement ps = con.prepareStatement(sql);

            if (!status.isEmpty()) {
                ps.setString(1, status);
            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                tableModel.addRow(new Object[]{
                        rs.getInt("vehicle_id"),
                        rs.getString("name"),
                        rs.getString("model"),
                        rs.getDouble("price"),
                        rs.getString("status")
                });
            }

            con.close();
            updateCounts();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage());
        }
    }

    // UPDATE SUMMARY COUNTS
    void updateCounts() {

        try {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                    "SELECT COUNT(*) AS total, " +
                    "SUM(CASE WHEN status='Available' THEN 1 ELSE 0 END) AS available, " +
                    "SUM(CASE WHEN status='Booked' THEN 1 ELSE 0 END) AS booked " +
                    "FROM vehicle");

            if (rs.next()) {
                totalLabel.setText(rs.getString("total"));
                availableLabel.setText(rs.getString("available"));
                bookedLabel.setText(rs.getString("booked"));
            }

            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Count Error: " + e.getMessage());
        }
    }

    // SEARCH VEHICLE
    void searchVehicle() {

        try {
            int id = Integer.parseInt(searchField.getText());

            tableModel.setRowCount(0);

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM vehicle WHERE vehicle_id=?");

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                tableModel.addRow(new Object[]{
                        rs.getInt("vehicle_id"),
                        rs.getString("name"),
                        rs.getString("model"),
                        rs.getDouble("price"),
                        rs.getString("status")
                });
            }

            con.close();

            if (tableModel.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this,
                        "Vehicle Not Found!");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Enter a valid Vehicle ID!");
        }
    }

    // DELETE VEHICLE
    void deleteVehicle() {

        try {
            int id = Integer.parseInt(searchField.getText());

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this vehicle?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION);

            if (choice != JOptionPane.YES_OPTION) return;

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM vehicle WHERE vehicle_id=?");

            ps.setInt(1, id);

            int result = ps.executeUpdate();

            con.close();

            if (result > 0) {
                JOptionPane.showMessageDialog(this,
                        "Vehicle Deleted Successfully!");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Vehicle Not Found!");
            }

            loadVehicles("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Cannot delete this vehicle. It may have a booking.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VehicleGUI());
    }
}
