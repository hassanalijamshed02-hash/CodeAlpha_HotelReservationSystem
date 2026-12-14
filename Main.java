
import java.util.ArrayList;
import java.util.Scanner;

class Room {
    int roomNumber;
    String type;
    double price;
    boolean isBooked;

    Room(int roomNumber, String type, double price) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.price = price;
        this.isBooked = false;
    }
}

class Reservation {
    String customerName;
    String phone;
    Room room;
    int nights;
    double totalBill;

    Reservation(String customerName, String phone, Room room, int nights) {
        this.customerName = customerName;
        this.phone = phone;
        this.room = room;
        this.nights = nights;
        this.totalBill = room.price * nights;
    }
}

public class Main {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Reservation> reservations = new ArrayList<>();

    public static void main(String[] args) {
        rooms.add(new Room(101, "Single", 3000));
        rooms.add(new Room(102, "Single", 3000));
        rooms.add(new Room(201, "Double", 5000));
        rooms.add(new Room(202, "Double", 5000));
        rooms.add(new Room(301, "Deluxe", 8000));

        int choice;

        do {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View All Rooms");
            System.out.println("2. View Available Rooms");
            System.out.println("3. Book a Room");
            System.out.println("4. View Reservations");
            System.out.println("5. Cancel Reservation");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    viewRooms(false);
                    break;
                case 2:
                    viewRooms(true);
                    break;
                case 3:
                    bookRoom();
                    break;
                case 4:
                    viewReservations();
                    break;
                case 5:
                    cancelReservation();
                    break;
                case 6:
                    System.out.println("Thank you for using our system!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 6);

        sc.close();
    }

    static int readInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            sc.next();
        }
        return sc.nextInt();
    }

    static void viewRooms(boolean availableOnly) {
        System.out.println("\nROOM DETAILS");
        System.out.println("Room No.  Type       Price/Night  Status");

        for (Room room : rooms) {
            if (!availableOnly || !room.isBooked) {
                System.out.printf("%-10d %-10s Rs.%-10.2f %s%n",
                        room.roomNumber, room.type, room.price,
                        room.isBooked ? "Booked" : "Available");
            }
        }
    }

    static void bookRoom() {
        viewRooms(true);

        System.out.print("\nEnter room number: ");
        int roomNumber = readInt();

        Room selectedRoom = null;

        for (Room room : rooms) {
            if (room.roomNumber == roomNumber && !room.isBooked) {
                selectedRoom = room;
                break;
            }
        }

        if (selectedRoom == null) {
            System.out.println("Room not available or invalid room number.");
            return;
        }

        sc.nextLine();

        System.out.print("Enter customer name: ");
        String name = sc.nextLine();

        System.out.print("Enter phone number: ");
        String phone = sc.nextLine();

        System.out.print("Enter number of nights: ");
        int nights = readInt();

        if (name.trim().isEmpty() || phone.trim().isEmpty() || nights <= 0) {
            System.out.println("Invalid customer details or number of nights.");
            return;
        }

        Reservation reservation = new Reservation(name, phone, selectedRoom, nights);
        reservations.add(reservation);
        selectedRoom.isBooked = true;

        System.out.println("\nRoom booked successfully!");
        System.out.println("Customer: " + name);
        System.out.println("Room: " + selectedRoom.roomNumber);
        System.out.println("Total Bill: Rs. " + reservation.totalBill);
    }

    static void viewReservations() {
        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }

        System.out.println("\nRESERVATION DETAILS");

        for (Reservation r : reservations) {
            System.out.println("----------------------------");
            System.out.println("Customer: " + r.customerName);
            System.out.println("Phone: " + r.phone);
            System.out.println("Room: " + r.room.roomNumber);
            System.out.println("Room Type: " + r.room.type);
            System.out.println("Nights: " + r.nights);
            System.out.println("Total Bill: Rs. " + r.totalBill);
        }
    }

    static void cancelReservation() {
        if (reservations.isEmpty()) {
            System.out.println("No reservations to cancel.");
            return;
        }

        System.out.print("Enter room number to cancel: ");
        int roomNumber = readInt();

        for (Reservation r : reservations) {
            if (r.room.roomNumber == roomNumber) {
                r.room.isBooked = false;
                reservations.remove(r);
                System.out.println("Reservation cancelled successfully!");
                return;
            }
        }

        System.out.println("Reservation not found.");
    }
}
