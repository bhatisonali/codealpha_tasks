
import java.util.*;
import java.io.*;

public class HotelManager {
    private ArrayList<Room> rooms = new ArrayList<>();
    private ArrayList<Booking> bookings = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);
    private int nextBookingId = 1001;

    public HotelManager() {
        rooms.add(new Room(101, "Single", 1500));
        rooms.add(new Room(102, "Single", 1500));
        rooms.add(new Room(201, "Double", 2500));
        rooms.add(new Room(202, "Double", 2500));
        rooms.add(new Room(301, "Deluxe", 4000));
        rooms.add(new Room(302, "Deluxe", 4000));

        loadBookings();
    }

    public void displayRooms() {
        System.out.println("\n========== ROOM DETAILS ==========");

        for (Room room : rooms) {
            System.out.println("Room: " + room.getRoomNumber()
                    + " | Type: " + room.getRoomType()
                    + " | Price per day: Rs." + room.getPrice()
                    + " | Status: "
                    + (room.isAvailable() ? "Available" : "Booked"));
        }
    }

    public void bookRoom() {
        displayRooms();

        System.out.print("\nEnter room number: ");
        int roomNumber;

        try {
            roomNumber = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid room number!");
            return;
        }

        Room selectedRoom = null;

        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                selectedRoom = room;
                break;
            }
        }

        if (selectedRoom == null || !selectedRoom.isAvailable()) {
            System.out.println("Room not available!");
            return;
        }

        System.out.print("Enter customer name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter phone number: ");
        String phone = sc.nextLine().trim();

        System.out.print("Enter number of days: ");
        int days;

        try {
            days = Integer.parseInt(sc.nextLine());
            if (days <= 0 || days > 365) {
                System.out.println("Invalid number of days!");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid number of days!");
            return;
        }

        if (name.isEmpty() || phone.isEmpty()) {
            System.out.println("Customer details cannot be empty!");
            return;
        }

        double amount = selectedRoom.getPrice() * days;

        Booking booking = new Booking(
                nextBookingId++, name, phone,
                roomNumber, days, amount
        );

        bookings.add(booking);
        selectedRoom.setAvailable(false);
        saveBookings();

        System.out.println("\nRoom booked successfully!");
        System.out.println("Booking ID: " + booking.getBookingId());
        System.out.println("Total Amount: Rs." + amount);
    }

    public void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found!");
            return;
        }

        System.out.println("\n========== BOOKING DETAILS ==========");

        for (Booking booking : bookings) {
            System.out.println("Booking ID: " + booking.getBookingId());
            System.out.println("Customer: " + booking.getCustomerName());
            System.out.println("Room Number: " + booking.getRoomNumber());
            System.out.println("Days: " + booking.getDays());
            System.out.println("Total Amount: Rs." + booking.getTotalAmount());
            System.out.println("-------------------------------------");
        }
    }

    public void cancelBooking() {
        System.out.print("Enter Booking ID: ");
        int id;

        try {
            id = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid Booking ID!");
            return;
        }

        Booking found = null;

        for (Booking booking : bookings) {
            if (booking.getBookingId() == id) {
                found = booking;
                break;
            }
        }

        if (found == null) {
            System.out.println("Booking not found!");
            return;
        }

        for (Room room : rooms) {
            if (room.getRoomNumber() == found.getRoomNumber()) {
                room.setAvailable(true);
                break;
            }
        }

        bookings.remove(found);
        saveBookings();

        System.out.println("Booking cancelled successfully!");
    }

    private void saveBookings() {
        try (PrintWriter writer = new PrintWriter(
                new FileWriter("bookings.txt"))) {
            for (Booking booking : bookings) {
                writer.println(booking.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Error saving bookings!");
        }
    }

    private void loadBookings() {
        File file = new File("bookings.txt");

        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(
                new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                Booking booking = Booking.fromFileString(line);
                bookings.add(booking);

                nextBookingId = Math.max(
                        nextBookingId, booking.getBookingId() + 1
                );

                for (Room room : rooms) {
                    if (room.getRoomNumber() == booking.getRoomNumber()) {
                        room.setAvailable(false);
                    }
                }
            }
        } catch (IOException | RuntimeException e) {
            System.out.println("Error loading booking records!");
        }
    }

    public void start() {
        while (true) {
            System.out.println("\n================================");
            System.out.println("     HOTEL RESERVATION SYSTEM");
            System.out.println("================================");
            System.out.println("1. View Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. View All Bookings");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    displayRooms();
                    break;
                case "2":
                    bookRoom();
                    break;
                case "3":
                    viewBookings();
                    break;
                case "4":
                    cancelBooking();
                    break;
                case "5":
                    saveBookings();
                    System.out.println("Thank you for using our system!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
