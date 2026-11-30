
package one;

import java.sql.*;
import java.util.Scanner;

public class Booking {

    // 1. Book a Vehicle
    public static void bookVehicle(Scanner sc) {
        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Customer ID: ");
            int cid = sc.nextInt();

            System.out.print("Enter Vehicle ID: ");
            int vid = sc.nextInt();

            System.out.print("Enter Number of Days: ");
            int days = sc.nextInt();

            if (days <= 0) {
                System.out.println("Enter valid number of days!");
                con.close();
                return;
            }

            // Check customer
            String checkCustomer =
                "SELECT * FROM customer WHERE customer_id=?";
            PreparedStatement cp = con.prepareStatement(checkCustomer);
            cp.setInt(1, cid);
            ResultSet cr = cp.executeQuery();

            if (!cr.next()) {
                System.out.println("Customer Not Found!");
                con.close();
                return;
            }

            // Check vehicle availability
            String checkVehicle =
                "SELECT price, status FROM vehicle WHERE vehicle_id=?";
            PreparedStatement vp = con.prepareStatement(checkVehicle);
            vp.setInt(1, vid);
            ResultSet vr = vp.executeQuery();

            if (!vr.next()) {
                System.out.println("Vehicle Not Found!");
                con.close();
                return;
            }

            if (!vr.getString("status").equals("Available")) {
                System.out.println("Vehicle is Not Available!");
                con.close();
                return;
            }

            double price = vr.getDouble("price");
            double amount = price * days;

            // Insert booking
            String sql = "INSERT INTO booking"
                + "(customer_id, vehicle_id, days, amount, status)"
                + " VALUES(?,?,?,?, 'Active')";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, cid);
            ps.setInt(2, vid);
            ps.setInt(3, days);
            ps.setDouble(4, amount);
            ps.executeUpdate();

            // Update vehicle status
            String update = "UPDATE vehicle SET status='Booked' WHERE vehicle_id=?";
            PreparedStatement up = con.prepareStatement(update);
            up.setInt(1, vid);
            up.executeUpdate();

            System.out.println("Vehicle Booked Successfully!");
            System.out.println("Total Amount: " + amount);

            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 2. View Bookings
    public static void viewBookings() {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM booking";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n----- BOOKING DETAILS -----");

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println("Booking ID: " + rs.getInt("booking_id"));
                System.out.println("Customer ID: " + rs.getInt("customer_id"));
                System.out.println("Vehicle ID: " + rs.getInt("vehicle_id"));
                System.out.println("Days: " + rs.getInt("days"));
                System.out.println("Amount: " + rs.getDouble("amount"));
                System.out.println("Status: " + rs.getString("status"));
                System.out.println("---------------------------");
            }

            if (!found) {
                System.out.println("No Bookings Found!");
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
 // Delete Old Test Booking
    public static void deleteBooking(Scanner sc) {
        try {
            Connection con = DBConnection.getConnection();

            System.out.println("Enter Booking ID to Delete: ");
            int id = sc.nextInt();

            // Delete return record
            String sql1 = "DELETE FROM vehicle_return WHERE booking_id=?";
            PreparedStatement ps1 = con.prepareStatement(sql1);
            ps1.setInt(1, id);
            ps1.executeUpdate();

            // Delete booking
            String sql2 = "DELETE FROM booking WHERE booking_id=?";
            PreparedStatement ps2 = con.prepareStatement(sql2);
            ps2.setInt(1, id);

            int result = ps2.executeUpdate();

            if (result > 0) {
                System.out.println("Return Record Deleted!");
                System.out.println("Booking Deleted Successfully!");
            } else {
                System.out.println("Booking Not Found!");
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
}

