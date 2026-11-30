
package one;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== CAR RENTAL SYSTEM =====");
            System.out.println("1. Vehicle Management");
            System.out.println("2. Customer Management");
            System.out.println("3. Booking Management");
            System.out.println("4. Return Vehicle");
            System.out.println("5. View Return Details");
            System.out.println("0. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\n1. Add Vehicle");
                    System.out.println("2. View Vehicles");
                    System.out.println("3. Search Vehicle");
                    System.out.println("4. Delete Vehicle");
                    System.out.println("5. Available Vehicles");
                    System.out.print("Enter Choice: ");

                    int v = sc.nextInt();

                    switch (v) {
                        case 1: Vehicle.addVehicle(sc); break;
                        case 2: Vehicle.viewVehicles(); break;
                        case 3: Vehicle.searchVehicle(sc); break;
                        case 4: Vehicle.deleteVehicle(sc); break;
                        case 5: Vehicle.availableVehicles(); break;
                        default: System.out.println("Invalid Choice!");
                    }
                    break;

                case 2:
                    System.out.println("\n1. Add Customer");
                    System.out.println("2. View Customers");
                    System.out.println("3. Search Customer");
                    System.out.println("4. Update Customer");
                    System.out.print("Enter Choice: ");

                    int c = sc.nextInt();

                    switch (c) {
                        case 1: Customer.addCustomer(sc); break;
                        case 2: Customer.viewCustomers(); break;
                        case 3: Customer.searchCustomer(sc); break;
                        case 4: Customer.updateCustomer(sc); break;
                        default: System.out.println("Invalid Choice!");
                    }
                    break;

                case 3:
                    System.out.println("\n1. Book Vehicle");
                    System.out.println("2. View Bookings");
                    System.out.println("3. Delete Old Booking");
                    System.out.print("Enter Choice: ");

                    int b = sc.nextInt();

                    switch (b) {
                        case 1: Booking.bookVehicle(sc); break;
                        case 2: Booking.viewBookings(); break;
                        case 3: Booking.deleteBooking(sc); break;
                        default: System.out.println("Invalid Choice!");
                    }
                    break;

                case 4:
                    ReturnVehicle.returnVehicle(sc);
                    break;

                case 5:
                    ReturnVehicle.viewReturns();
                    break;

                case 0:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}
