
package one;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ReturnGUI extends JFrame {

    JTextField bookingField;
    JTable table;
    DefaultTableModel model;

    Color navy = new Color(20, 30, 55);
    Color blue = new Color(52, 120, 246);
    Color background = new Color(240, 244, 250);

    ReturnGUI() {

        setTitle("Return Management");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // SIDEBAR
        JPanel sidebar = new JPanel(new GridLayout(10, 1, 5, 5));
        sidebar.setBackground(navy);
        sidebar.setPreferredSize(new Dimension(210, 700));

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
        JLabel heading = new JLabel("RETURN MANAGEMENT");
        heading.setFont(new Font("Arial", Font.BOLD, 26));
        heading.setForeground(navy);

        JLabel subtitle = new JLabel("Manage returned vehicles and payment records");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);

        JPanel header = new JPanel(new GridLayout(2, 1, 5, 5));
        header.setBackground(background);
        header.add(heading);
        header.add(subtitle);

        main.add(header, BorderLayout.NORTH);

        // CENTER PANEL
        JPanel center = new JPanel(new BorderLayout(15, 15));
        center.setBackground(background);

        // RETURN FORM
        JPanel form = new JPanel(new GridLayout(2, 2, 15, 15));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createTitledBorder("Return Vehicle"));

        JLabel bookingLabel = new JLabel("Enter Booking ID:");
        bookingLabel.setFont(new Font("Arial", Font.BOLD, 14));

        bookingField = new JTextField();
        bookingField.setFont(new Font("Arial", Font.PLAIN, 15));

        JButton returnButton = createButton(
            "Return Vehicle", new Color(39, 174, 96));

        JButton viewButton = createButton(
            "View All Returns", blue);

        form.add(bookingLabel);
        form.add(bookingField);
        form.add(returnButton);
        form.add(viewButton);

        center.add(form, BorderLayout.NORTH);

        // RETURN TABLE
        model = new DefaultTableModel(
            new String[]{"Return ID", "Booking ID", "Return Date", "Total Amount"}, 0
        );

        table = new JTable(model);
        table.setRowHeight(32);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.getTableHeader().setBackground(navy);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createTitledBorder("Return History"));

        center.add(scroll, BorderLayout.CENTER);

        // BOTTOM INFORMATION
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottom.setBackground(Color.WHITE);

        JLabel info = new JLabel(
            "  Return a vehicle using its active Booking ID. The vehicle becomes available again."
        );
        info.setFont(new Font("Arial", Font.PLAIN, 13));
        info.setForeground(navy);

        bottom.add(info);
        center.add(bottom, BorderLayout.SOUTH);

        main.add(center, BorderLayout.CENTER);
        add(main, BorderLayout.CENTER);

        // BUTTON ACTIONS
        returnButton.addActionListener(e -> returnVehicle());
        viewButton.addActionListener(e -> loadReturns());

        loadReturns();
        setVisible(true);
    }

    JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 13));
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
                    new CustomerGUI();
                    dispose();
                    break;

                case "Bookings":
                    new BookingGUI();
                    dispose();
                    break;

                case "Returns":
                    loadReturns();
                    break;

                case "Close":
                    dispose();
                    break;
            }
        });

        sidebar.add(button);
    }

    void returnVehicle() {

        Connection con = null;

        try {
            int bookingId = Integer.parseInt(bookingField.getText().trim());

            con = DBConnection.getConnection();

            if (con == null) {
                throw new SQLException("Database connection failed!");
            }

            con.setAutoCommit(false);

            PreparedStatement check = con.prepareStatement(
                "SELECT vehicle_id, amount FROM booking WHERE booking_id=? AND status='Active'"
            );

            check.setInt(1, bookingId);
            ResultSet rs = check.executeQuery();

            if (!rs.next()) {
                con.rollback();
                con.close();

                JOptionPane.showMessageDialog(this,
                    "Active Booking Not Found!");
                return;
            }

            int vehicleId = rs.getInt("vehicle_id");
            double amount = rs.getDouble("amount");

            PreparedStatement insert = con.prepareStatement(
                "INSERT INTO vehicle_return(booking_id, return_date, total_amount) VALUES(?, CURDATE(), ?)"
            );

            insert.setInt(1, bookingId);
            insert.setDouble(2, amount);
            insert.executeUpdate();

            PreparedStatement updateBooking = con.prepareStatement(
                "UPDATE booking SET status='Returned' WHERE booking_id=?"
            );

            updateBooking.setInt(1, bookingId);
            updateBooking.executeUpdate();

            PreparedStatement updateVehicle = con.prepareStatement(
                "UPDATE vehicle SET status='Available' WHERE vehicle_id=?"
            );

            updateVehicle.setInt(1, vehicleId);
            updateVehicle.executeUpdate();

            con.commit();
            con.close();

            JOptionPane.showMessageDialog(this,
                "Vehicle Returned Successfully!");

            bookingField.setText("");
            loadReturns();

        } catch (Exception e) {

            try {
                if (con != null) {
                    con.rollback();
                    con.close();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage());
        }
    }

    void loadReturns() {

        try {
            model.setRowCount(0);

            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT * FROM vehicle_return ORDER BY return_id DESC"
            );

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("return_id"),
                    rs.getInt("booking_id"),
                    rs.getDate("return_date"),
                    rs.getDouble("total_amount")
                });
            }

            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ReturnGUI());
    }
}
