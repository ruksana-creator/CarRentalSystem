
package one;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Dashboard extends JFrame {

    JPanel contentPanel;

    Color darkBlue = new Color(20, 30, 55);
    Color lightBlue = new Color(235, 243, 255);

    Dashboard() {

        setTitle("Car Rental Management System");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // SIDEBAR
        JPanel sidebar = new JPanel();
        sidebar.setBackground(darkBlue);
        sidebar.setPreferredSize(new Dimension(240, 700));
        sidebar.setLayout(new BorderLayout());

        JLabel heading = new JLabel(
                "<html><center>CAR<br>RENTAL</center></html>",
                JLabel.CENTER);

        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Arial", Font.BOLD, 27));
        heading.setBorder(BorderFactory.createEmptyBorder(30, 10, 30, 10));

        sidebar.add(heading, BorderLayout.NORTH);

        JPanel menu = new JPanel(new GridLayout(7, 1, 8, 12));
        menu.setBackground(darkBlue);
        menu.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));

        addButton(menu, "Dashboard");
        addButton(menu, "Vehicle Management");
        addButton(menu, "Customer Management");
        addButton(menu, "Booking Management");
        addButton(menu, "Return Management");
        addButton(menu, "Exit");

        sidebar.add(menu, BorderLayout.CENTER);

        add(sidebar, BorderLayout.WEST);

        // MAIN PANEL
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(lightBlue);

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(BorderFactory.createEmptyBorder(25, 35, 25, 20));

        JLabel title = new JLabel("CAR RENTAL MANAGEMENT SYSTEM");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(darkBlue);

        JLabel subtitle = new JLabel("Manage your vehicles, customers and bookings");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);

        JPanel headingPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        headingPanel.setBackground(Color.WHITE);
        headingPanel.add(title);
        headingPanel.add(subtitle);

        header.add(headingPanel, BorderLayout.WEST);

        mainPanel.add(header, BorderLayout.NORTH);

        // CENTER CONTENT
        contentPanel = new JPanel(new GridLayout(2, 2, 25, 25));
        contentPanel.setBackground(lightBlue);
        contentPanel.setBorder(
                BorderFactory.createEmptyBorder(45, 45, 45, 45));

        addCard("VEHICLES", "Manage and view vehicles",
                new Color(52, 120, 220), "Vehicle Management");

        addCard("CUSTOMERS", "Manage customer details",
                new Color(20, 160, 130), "Customer Management");

        addCard("BOOKINGS", "Book your favourite vehicles",
                new Color(230, 145, 45), "Booking Management");

        addCard("RETURNS", "Manage vehicle returns",
                new Color(145, 90, 190), "Return Management");

        mainPanel.add(contentPanel, BorderLayout.CENTER);

        // FOOTER
        JLabel footer = new JLabel(
                "  Car Rental Management System | Java + MySQL",
                JLabel.CENTER);

        footer.setFont(new Font("Arial", Font.PLAIN, 13));
        footer.setForeground(Color.GRAY);
        footer.setBorder(BorderFactory.createEmptyBorder(12, 5, 15, 5));

        mainPanel.add(footer, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    // SIDEBAR BUTTONS
    void addButton(JPanel panel, String name) {

        JButton button = new JButton(name);

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(new Color(40, 55, 85));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addActionListener(e -> {

            if (name.equals("Vehicle Management")) {
                new VehicleGUI();

            } else if (name.equals("Customer Management")) {
                new CustomerGUI();

            } else if (name.equals("Booking Management")) {
                new BookingGUI();

            } else if (name.equals("Return Management")) {
                new ReturnGUI();

            } else if (name.equals("Dashboard")) {
                JOptionPane.showMessageDialog(this,
                        "Welcome to Car Rental Dashboard!");

            } else if (name.equals("About")) {
                JOptionPane.showMessageDialog(this,
                        "Car Rental Management System\nDeveloped using Java, JDBC and MySQL.");

            } else if (name.equals("Exit")) {
                System.exit(0);
            }
        });

        panel.add(button);
    }

    // INTERACTIVE CENTER CARDS
    void addCard(String name, String description,
                 Color cardColor, String module) {

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(cardColor);

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(cardColor.darker(), 2),
                BorderFactory.createEmptyBorder(20, 15, 20, 15)));

        JLabel title = new JLabel(name);
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(Color.WHITE);

        JLabel details = new JLabel(description);
        details.setFont(new Font("Arial", Font.PLAIN, 15));
        details.setForeground(Color.WHITE);

        JLabel click = new JLabel("Click to Open");
        click.setFont(new Font("Arial", Font.BOLD, 13));
        click.setForeground(Color.WHITE);

        JPanel textPanel = new JPanel(new GridLayout(3, 1, 5, 12));
        textPanel.setBackground(cardColor);

        textPanel.add(title);
        textPanel.add(details);
        textPanel.add(click);

        card.add(textPanel);

        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // CLICK ACTION
        card.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent e) {
                openModule(module);
            }

            // HOVER EFFECT
            public void mouseEntered(MouseEvent e) {
                card.setBackground(cardColor.brighter());
                textPanel.setBackground(cardColor.brighter());
            }

            public void mouseExited(MouseEvent e) {
                card.setBackground(cardColor);
                textPanel.setBackground(cardColor);
            }
        });

        contentPanel.add(card);
    }

    // OPEN MODULE
    void openModule(String module) {

        if (module.equals("Vehicle Management")) {
            new VehicleGUI();

        } else if (module.equals("Customer Management")) {
            new CustomerGUI();

        } else if (module.equals("Booking Management")) {
            new BookingGUI();

        } else if (module.equals("Return Management")) {
            new ReturnGUI();
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new Dashboard());
    }
}
