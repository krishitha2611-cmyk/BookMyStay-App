import java.util.*;

// Shared Booking System
class BookingSystem {

    int availableRooms = 2; // shared resource

    // synchronized method (critical section)
    public synchronized void bookRoom(String guestName) {

        if (availableRooms > 0) {
            System.out.println(guestName + " is booking...");

            // simulate delay
            try { Thread.sleep(100); } catch (Exception e) {}

            availableRooms--;
            System.out.println(guestName + " booked successfully! Rooms left: " + availableRooms);
        } else {
            System.out.println(guestName + " failed to book. No rooms available!");
        }
    }
}

// Thread class
class BookingThread extends Thread {
    BookingSystem system;
    String guestName;

    BookingThread(BookingSystem system, String guestName) {
        this.system = system;
        this.guestName = guestName;
    }

    public void run() {
        system.bookRoom(guestName);
    }
}

public class UseCase11ConcurrentBookingSimulation {

    public static void main(String[] args) {

        BookingSystem system = new BookingSystem();

        // Multiple guests (threads)
        BookingThread t1 = new BookingThread(system, "Guest1");
        BookingThread t2 = new BookingThread(system, "Guest2");
        BookingThread t3 = new BookingThread(system, "Guest3");

        // Start threads (simultaneous booking)
        t1.start();
        t2.start();
        t3.start();
    }
}