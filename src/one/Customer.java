
package one;

import java.sql.*;
import java.util.Scanner;

public class Customer {

    // 1. Add Customer
    public static void addCustomer(Scanner sc) {
        try {
            Connection con = DBConnection.getConnection();

            sc.nextLine();

            System.out.println("Enter Customer Name: ");
            String name = sc.nextLine();

            System.out.println("Enter Phone Number: ");
            String phone = sc.nextLine();

            System.out.println("Enter Email: ");
            String email = sc.nextLine();

            String sql = "INSERT INTO customer(name, phone, email) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, email);

            ps.executeUpdate();

            System.out.println("Customer Registered Successfully!");

            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 2. View Customers
    public static void viewCustomers() {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM customer";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n----- CUSTOMER DETAILS -----");

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println("Customer ID: " + rs.getInt("customer_id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Phone: " + rs.getString("phone"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("----------------------------");
            }

            if (!found) {
                System.out.println("No Customers Found!");
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 3. Search Customer
    public static void searchCustomer(Scanner sc) {
        try {
            Connection con = DBConnection.getConnection();

            System.out.println("Enter Customer ID: ");
            int id = sc.nextInt();

            String sql = "SELECT * FROM customer WHERE customer_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Customer Found!");
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Phone: " + rs.getString("phone"));
                System.out.println("Email: " + rs.getString("email"));
            } else {
                System.out.println("Customer Not Found!");
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 4. Update Customer
    public static void updateCustomer(Scanner sc) {
        try {
            Connection con = DBConnection.getConnection();

            System.out.println("Enter Customer ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter New Phone Number: ");
            String phone = sc.nextLine();

            System.out.println("Enter New Email: ");
            String email = sc.nextLine();

            String sql = "UPDATE customer SET phone=?, email=? WHERE customer_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, phone);
            ps.setString(2, email);
            ps.setInt(3, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Customer Updated Successfully!");
            } else {
                System.out.println("Customer Not Found!");
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
