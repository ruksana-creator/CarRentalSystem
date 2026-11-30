
package one;

class Node {

    int id;
    String name;
    Node next;

    Node(int id, String name) {
        this.id = id;
        this.name = name;
        this.next = null;
    }
}

class VehicleList {

    Node head;

    // Insert vehicle
    void insert(int id, String name) {

        Node n = new Node(id, name);

        if (head == null) {
            head = n;
        } else {
            Node temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = n;
        }

        
    }

    // Display vehicles
    void display() {

        Node temp = head;

        if (temp == null) {
            System.out.println("No Vehicles Found!");
            return;
        }

        while (temp != null) {
            System.out.println(temp.id + " - " + temp.name);
            temp = temp.next;
        }
    }

    // Search vehicle
    void search(int id) {

        Node temp = head;

        while (temp != null) {

            if (temp.id == id) {
                System.out.println("Vehicle Found: " + temp.name);
                return;
            }

            temp = temp.next;
        }

        System.out.println("Vehicle Not Found!");
    }

    // Delete vehicle
    void delete(int id) {

        if (head == null) {
            System.out.println("List is Empty!");
            return;
        }

        if (head.id == id) {
            head = head.next;
            System.out.println("Vehicle Deleted!");
            return;
        }

        Node temp = head;

        while (temp.next != null && temp.next.id != id) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Vehicle Not Found!");
        } else {
            temp.next = temp.next.next;
            System.out.println("Vehicle Deleted!");
        }
    }
}
