
package one;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.sql.*;

public class BookingGUI extends JFrame {

    JTextField customerField, vehicleField, daysField;
    JTable table;
    DefaultTableModel model;

    JLabel totalLabel, activeLabel, revenueLabel;

    Color navy = new Color(25, 35, 60);
    Color background = new Color(242, 246, 253);
    Color blue = new Color(55, 115, 220);
    Color green = new Color(25, 160, 125);
    Color orange = new Color(235, 145, 45);

    BookingGUI() {

        setTitle("Booking Management");
        setSize(1150, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // SIDEBAR
        JPanel sidebar = new JPanel(new GridLayout(8, 1, 5, 10));
        sidebar.setBackground(navy);
        sidebar.setPreferredSize(new Dimension(210, 750));
        sidebar.setBorder(BorderFactory.createEmptyBorder(25, 12, 25, 12));

        JLabel logo = new JLabel("  CAR RENTAL");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 21));
        sidebar.add(logo);

        addMenu(sidebar, "Dashboard");
        addMenu(sidebar, "Inventory");
        addMenu(sidebar, "Customers");
        addMenu(sidebar, "Bookings");
        addMenu(sidebar, "Returns");
        addMenu(sidebar, "View Bookings");
        addMenu(sidebar, "Close");

        add(sidebar, BorderLayout.WEST);

        // MAIN PANEL
        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBackground(background);
        main.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        // HEADER
        JPanel header = new JPanel(new GridLayout(2, 1, 5, 5));
        header.setBackground(background);

        JLabel title = new JLabel("BOOKING MANAGEMENT");
        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(navy);

        JLabel subtitle = new JLabel(
                "Manage vehicle reservations and booking details");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);

        header.add(title);
        header.add(subtitle);

        main.add(header, BorderLayout.NORTH);

        // CENTER
        JPanel center = new JPanel(new BorderLayout(15, 18));
        center.setBackground(background);

        // SUMMARY CARDS
        JPanel cards = new JPanel(new GridLayout(1, 3, 15, 15));
        cards.setBackground(background);

        totalLabel = new JLabel("0");
        activeLabel = new JLabel("0");
        revenueLabel = new JLabel("Rs. 0");

        cards.add(createCard("TOTAL BOOKINGS", totalLabel, blue));
        cards.add(createCard("ACTIVE BOOKINGS", activeLabel, green));
        cards.add(createCard("TOTAL REVENUE", revenueLabel, orange));

        center.add(cards, BorderLayout.NORTH);

        // BOOKING FORM
        JPanel form = new JPanel(new GridLayout(2, 4, 12, 10));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("  Create New Booking  "),
                BorderFactory.createEmptyBorder(12, 15, 15, 15)));

        customerField = new JTextField();
        vehicleField = new JTextField();
        daysField = new JTextField();

        form.add(createLabel("Customer ID"));
        form.add(createLabel("Vehicle ID"));
        form.add(createLabel("Number of Days"));
        form.add(new JLabel(""));

        form.add(customerField);
        form.add(vehicleField);
        form.add(daysField);

        JButton bookButton = createButton("BOOK VEHICLE", green);
        form.add(bookButton);

        bookButton.addActionListener(e -> bookVehicle());

        // BOOKING TABLE
        JPanel tablePanel = new JPanel(new BorderLayout(10, 10));
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createTitledBorder(
                "  Booking History  "));

        model = new DefaultTableModel(
                new String[]{"Booking ID", "Customer ID", "Vehicle ID",
                        "Days", "Amount", "Status"}, 0) {

            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(32);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setSelectionBackground(new Color(210, 225, 250));
        table.setGridColor(new Color(225, 230, 240));

        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 14));
        table.getTableHeader().setBackground(navy);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setPreferredSize(
                new Dimension(100, 35));

        DefaultTableCellRenderer renderer =
                new DefaultTableCellRenderer();

        renderer.setHorizontalAlignment(JLabel.CENTER);

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i)
                    .setCellRenderer(renderer);
        }

        tablePanel.add(new JScrollPane(table), BorderLayout.CENTER);

        // TABLE BUTTONS
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 12));
        bottom.setBackground(background);

        JButton viewButton = createButton("VIEW ALL BOOKINGS", blue);
        JButton refreshButton = createButton("REFRESH", navy);

        bottom.add(viewButton);
        bottom.add(refreshButton);

        viewButton.addActionListener(e -> loadBookings());
        refreshButton.addActionListener(e -> loadBookings());

        tablePanel.add(bottom, BorderLayout.SOUTH);

        JPanel content = new JPanel(new BorderLayout(15, 18));
        content.setBackground(background);
        content.add(form, BorderLayout.NORTH);
        content.add(tablePanel, BorderLayout.CENTER);

        center.add(content, BorderLayout.CENTER);

        main.add(center, BorderLayout.CENTER);

        // FOOTER
        JLabel footer = new JLabel(
                "  Car Rental Management System | Booking Module",
                JLabel.CENTER);

        footer.setForeground(Color.GRAY);
        footer.setBorder(BorderFactory.createEmptyBorder(10, 5, 5, 5));

        main.add(footer, BorderLayout.SOUTH);

        add(main, BorderLayout.CENTER);

        loadBookings();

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

            if (name.equals("Inventory")) {
                new VehicleGUI();

            } else if (name.equals("Customers")) {
                new CustomerGUI();

            } else if (name.equals("Bookings")
                    || name.equals("View Bookings")) {
                loadBookings();

            } else if (name.equals("Returns")) {
                new ReturnGUI();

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
        value.setFont(new Font("Arial", Font.BOLD, 27));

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

    // BOOK VEHICLE
    void bookVehicle() {

        try {

            int customerId = Integer.parseInt(customerField.getText());
            int vehicleId = Integer.parseInt(vehicleField.getText());
            int days = Integer.parseInt(daysField.getText());

            if (days <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Enter valid number of days!");
                return;
            }

            Connection con = DBConnection.getConnection();

            PreparedStatement check = con.prepareStatement(
                    "SELECT price FROM vehicle WHERE vehicle_id=? AND status='Available'");

            check.setInt(1, vehicleId);
            ResultSet rs = check.executeQuery();

            if (!rs.next()) {
                JOptionPane.showMessageDialog(this,
                        "Vehicle Not Available!");
                con.close();
                return;
            }

            double price = rs.getDouble("price");
            double amount = price * days;

            PreparedStatement customerCheck = con.prepareStatement(
                    "SELECT customer_id FROM customer WHERE customer_id=?");

            customerCheck.setInt(1, customerId);

            ResultSet customerRs = customerCheck.executeQuery();

            if (!customerRs.next()) {
                JOptionPane.showMessageDialog(this,
                        "Customer Not Found!");
                con.close();
                return;
            }

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO booking(customer_id, vehicle_id, days, amount, status) VALUES(?,?,?,?,?)");

            ps.setInt(1, customerId);
            ps.setInt(2, vehicleId);
            ps.setInt(3, days);
            ps.setDouble(4, amount);
            ps.setString(5, "Active");

            ps.executeUpdate();

            PreparedStatement update = con.prepareStatement(
                    "UPDATE vehicle SET status='Booked' WHERE vehicle_id=?");

            update.setInt(1, vehicleId);
            update.executeUpdate();

            con.close();

            JOptionPane.showMessageDialog(this,
                    "Booking Successful!\n\nTotal Amount: Rs. " + amount);

            customerField.setText("");
            vehicleField.setText("");
            daysField.setText("");

            loadBookings();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "Please enter valid ID and days!");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage());
        }
    }

    // LOAD BOOKINGS
    void loadBookings() {

        try {

            model.setRowCount(0);

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                    "SELECT * FROM booking");

            while (rs.next()) {

                model.addRow(new Object[]{
                        rs.getInt("booking_id"),
                        rs.getInt("customer_id"),
                        rs.getInt("vehicle_id"),
                        rs.getInt("days"),
                        rs.getDouble("amount"),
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
                    "SUM(CASE WHEN status='Active' THEN 1 ELSE 0 END) AS active, " +
                    "SUM(amount) AS revenue FROM booking");

            if (rs.next()) {

                totalLabel.setText(rs.getString("total"));
                activeLabel.setText(rs.getString("active"));
                revenueLabel.setText("Rs. " +
                        rs.getDouble("revenue"));
            }

            con.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Count Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new BookingGUI());
    }
}
