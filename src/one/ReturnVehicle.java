
package one;

import java.sql.*;
import java.util.Scanner;

public class ReturnVehicle {

    public static void returnVehicle(Scanner sc) {
        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Booking ID: ");
            int id = sc.nextInt();

            // Find active booking
            String sql = "SELECT * FROM booking WHERE booking_id=? AND status='Active'";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Active Booking Not Found!");
                con.close();
                return;
            }

            int vehicleId = rs.getInt("vehicle_id");
            double amount = rs.getDouble("amount");

            // Save return details
            String insert = "INSERT INTO vehicle_return"
                + "(booking_id, return_date, total_amount)"
                + " VALUES(?, CURRENT_DATE, ?)";

            PreparedStatement rp = con.prepareStatement(insert);
            rp.setInt(1, id);
            rp.setDouble(2, amount);
            rp.executeUpdate();

            // Update booking status
            String updateBooking =
                "UPDATE booking SET status='Returned' WHERE booking_id=?";
            PreparedStatement bp = con.prepareStatement(updateBooking);
            bp.setInt(1, id);
            bp.executeUpdate();

            // Make vehicle available
            String updateVehicle =
                "UPDATE vehicle SET status='Available' WHERE vehicle_id=?";
            PreparedStatement vp = con.prepareStatement(updateVehicle);
            vp.setInt(1, vehicleId);
            vp.executeUpdate();

            System.out.println("Vehicle Returned Successfully!");
            System.out.println("Total Amount: " + amount);

            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // View Return Details
    public static void viewReturns() {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM vehicle_return";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n----- RETURN DETAILS -----");

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println("Return ID: " + rs.getInt("return_id"));
                System.out.println("Booking ID: " + rs.getInt("booking_id"));
                System.out.println("Return Date: " + rs.getDate("return_date"));
                System.out.println("Total Amount: " + rs.getDouble("total_amount"));
                System.out.println("--------------------------");
            }

            if (!found) {
                System.out.println("No Return Records Found!");
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
