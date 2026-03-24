import java.util.*;

// Reservation class
class Reservation {
    String id;
    String guestName;
    int roomNumber;

    Reservation(String id, String guestName, int roomNumber) {
        this.id = id;
        this.guestName = guestName;
        this.roomNumber = roomNumber;
    }
}

public class UseCase8BookingHistoryReport {

    public static void main(String[] args) {

        // Booking history list (stores confirmed bookings)
        List<Reservation> bookingHistory = new ArrayList<>();

        // Add confirmed reservations
        bookingHistory.add(new Reservation("R101", "John", 101));
        bookingHistory.add(new Reservation("R102", "Alice", 102));
        bookingHistory.add(new Reservation("R103", "David", 103));

        // Display booking history
        System.out.println("Booking History:");
        for (Reservation r : bookingHistory) {
            System.out.println(r.id + " | " + r.guestName + " | Room " + r.roomNumber);
        }

        // Generate simple report
        System.out.println("\nReport:");
        System.out.println("Total Bookings: " + bookingHistory.size());
    }
}