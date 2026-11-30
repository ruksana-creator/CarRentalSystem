
package one;

import java.sql.*;
import java.util.Scanner;

public class Vehicle {

    static VehicleList list = new VehicleList();

    // 1. Add Vehicle
    public static void addVehicle(Scanner sc) {
        try {
            Connection con = DBConnection.getConnection();

            sc.nextLine();

            System.out.println("Enter Vehicle Name: ");
            String name = sc.nextLine();

            System.out.println("Enter Model: ");
            String model = sc.nextLine();

            System.out.println("Enter Price Per Day: ");
            double price = sc.nextDouble();

            String sql = "INSERT INTO vehicle(name, model, price) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS
            );

            ps.setString(1, name);
            ps.setString(2, model);
            ps.setDouble(3, price);

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                int id = rs.getInt(1);
                list.insert(id, name);
            }

            System.out.println("Vehicle Added Successfully!");

            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 2. View All Vehicles
    public static void viewVehicles() {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM vehicle";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            list.head = null;

            System.out.println("\n----- VEHICLE DETAILS -----");

            boolean found = false;

            while (rs.next()) {
                found = true;

                int id = rs.getInt("vehicle_id");
                String name = rs.getString("name");
                String model = rs.getString("model");
                double price = rs.getDouble("price");
                String status = rs.getString("status");

                list.insert(id, name);

                System.out.println("ID: " + id);
                System.out.println("Name: " + name);
                System.out.println("Model: " + model);
                System.out.println("Price: Rs." + price);
                System.out.println("Status: " + status);
                System.out.println("--------------------------");
            }

            if (!found) {
                System.out.println("No Vehicles Found!");
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 3. Search Vehicle
    public static void searchVehicle(Scanner sc) {
        try {
            Connection con = DBConnection.getConnection();

            System.out.println("Enter Vehicle ID: ");
            int id = sc.nextInt();

            String sql = "SELECT * FROM vehicle WHERE vehicle_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Vehicle Found!");
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Model: " + rs.getString("model"));
                System.out.println("Price: Rs." + rs.getDouble("price"));
                System.out.println("Status: " + rs.getString("status"));
            } else {
                System.out.println("Vehicle Not Found!");
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 4. Delete Vehicle
    public static void deleteVehicle(Scanner sc) {
        try {
            Connection con = DBConnection.getConnection();

            System.out.println("Enter Vehicle ID: ");
            int id = sc.nextInt();

            String sql = "DELETE FROM vehicle WHERE vehicle_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                list.delete(id);
                System.out.println("Vehicle Deleted Successfully!");
            } else {
                System.out.println("Vehicle Not Found!");
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Cannot delete vehicle: " + e.getMessage());
        }
    }

    // 5. View Available Vehicles
    public static void availableVehicles() {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM vehicle WHERE status='Available'";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n----- AVAILABLE VEHICLES -----");

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println(
                    rs.getInt("vehicle_id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("model") + " | Rs." +
                    rs.getDouble("price")
                );
            }

            if (!found) {
                System.out.println("No Available Vehicles!");
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
