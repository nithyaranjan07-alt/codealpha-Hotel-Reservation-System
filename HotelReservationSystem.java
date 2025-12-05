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
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Room> rooms = new ArrayList<>();
        rooms.add(new Room(101, "Single"));
        rooms.add(new Room(102, "Double"));
        rooms.add(new Room(103, "Suite"));
        rooms.add(new Room(104, "Single"));
        rooms.add(new Room(105, "Double"));

        while (true) {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View All Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1 -> {
                    System.out.println("\nRoom List:");
                    if (rooms.isEmpty()) {
                        System.out.println("No rooms available.");
                    } else {
                        for (Room r : rooms) {
                            System.out.println("Room " + r.roomNumber + " | Type: " + r.type + " | Status: " + (r.isBooked ? "Booked" : "Available"));
                        }
                    }
                }
                case 2 -> {
                    System.out.print("Enter room number to book: ");
                    int rn = sc.nextInt();
                    sc.nextLine(); // Consume newline
                    Room found = rooms.stream().filter(r -> r.roomNumber == rn).findFirst().orElse(null);

                    if (found == null) {
                        System.out.println("Room not found!");
                    } else if (found.isBooked) {
                        System.out.println("Room already booked!");
                    } else {
                        found.isBooked = true;
                        System.out.println("Room " + rn + " booked successfully!");
                    }
                }
                case 3 -> {
                    System.out.print("Enter room number to cancel: ");
                    int rn = sc.nextInt();
                    sc.nextLine(); // Consume newline
                    Room found = rooms.stream().filter(r -> r.roomNumber == rn).findFirst().orElse(null);

                    if (found == null) {
                        System.out.println("Room not found!");
                    } else if (!found.isBooked) {
                        System.out.println("Room is not booked yet!");
                    } else {
                        found.isBooked = false;
                        System.out.println("Booking cancelled for room " + rn);
                    }
                }
                case 4 -> {
                    System.out.println("Exiting system... Thank you!");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}