import java.io.*;
import java.util.*;

// Reservation class (Serializable)
class Reservation implements Serializable {
    String id;
    String guestName;

    Reservation(String id, String guestName) {
        this.id = id;
        this.guestName = guestName;
    }
}

public class UseCase12DataPersistenceRecovery {

    public static void main(String[] args) {

        String fileName = "data.txt";

        // Data to save
        List<Reservation> bookings = new ArrayList<>();
        bookings.add(new Reservation("R101", "John"));
        bookings.add(new Reservation("R102", "Alice"));

        Map<String, Integer> inventory = new HashMap<>();
        inventory.put("Single", 5);
        inventory.put("Double", 3);

        // ---------- SAVE DATA ----------
        try {
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fileName));
            out.writeObject(bookings);
            out.writeObject(inventory);
            out.close();
            System.out.println("Data saved successfully!");
        } catch (Exception e) {
            System.out.println("Error saving data!");
        }

        // ---------- LOAD DATA ----------
        try {
            ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName));

            List<Reservation> loadedBookings = (List<Reservation>) in.readObject();
            Map<String, Integer> loadedInventory = (Map<String, Integer>) in.readObject();

            in.close();

            // Display restored data
            System.out.println("\nRecovered Bookings:");
            for (Reservation r : loadedBookings) {
                System.out.println(r.id + " - " + r.guestName);
            }

            System.out.println("\nRecovered Inventory:");
            System.out.println(loadedInventory);

        } catch (Exception e) {
            System.out.println("No previous data found or file corrupted!");
        }
    }
}