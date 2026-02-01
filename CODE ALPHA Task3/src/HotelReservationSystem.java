import java.util.*;

class Room {
    int roomNumber;
    String type;
    boolean isBooked;

    Room(int roomNumber, String type) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.isBooked = false;
    }
}

public class HotelReservationSystem {

    static ArrayList<Room> rooms = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Deluxe"));
        rooms.add(new Room(103, "Suite"));

        int choice;
        do {
            System.out.println("\n1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewRooms();
                    break;
                case 2:
                    bookRoom(sc);
                    break;
                case 3:
                    cancelBooking(sc);
                    break;
            }
        } while (choice != 4);
    }

    static void viewRooms() {
        for (Room r : rooms) {
            System.out.println(r.roomNumber + " | " + r.type + " | " +
                    (r.isBooked ? "Booked" : "Available"));
        }
    }

    static void bookRoom(Scanner sc) {
        System.out.print("Enter room number: ");
        int num = sc.nextInt();

        for (Room r : rooms) {
            if (r.roomNumber == num && !r.isBooked) {
                r.isBooked = true;
                System.out.println("Room booked successfully.");
                return;
            }
        }
        System.out.println("Room not available.");
    }

    static void cancelBooking(Scanner sc) {
        System.out.print("Enter room number: ");
        int num = sc.nextInt();

        for (Room r : rooms) {
            if (r.roomNumber == num && r.isBooked) {
                r.isBooked = false;
                System.out.println("Booking cancelled.");
                return;
            }
        }
        System.out.println("No booking found.");
    }
}
