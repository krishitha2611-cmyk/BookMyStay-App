import java.util.HashMap;
import java.util.Map;

/**
 * ==============================================================
 * UC3 - Centralized Room Inventory Management
 * ==============================================================
 *
 * Goal:
 * Manage hotel room availability using a centralized HashMap.
 *
 * Actor:
 * RoomInventory – manages room availability across the system.
 */

class RoomInventory {

    // HashMap to store room type and availability
    private HashMap<String, Integer> inventory;

    // Constructor to initialize inventory
    public RoomInventory() {

        inventory = new HashMap<>();

        // Register room types with counts
        inventory.put("Single Room", 10);
        inventory.put("Double Room", 8);
        inventory.put("Deluxe Room", 5);
    }

    // Retrieve availability
    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    // Update availability
    public void updateAvailability(String roomType, int count) {
        inventory.put(roomType, count);
    }

    // Display inventory
    public void displayInventory() {

        System.out.println("Current Room Inventory:");

        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}

public class UseCase3RoomInventory {

    public static void main(String[] args) {

        // Initialize inventory
        RoomInventory inventory = new RoomInventory();

        // Display current inventory
        inventory.displayInventory();

        // Check availability
        System.out.println("\nAvailable Deluxe Rooms: "
                + inventory.getAvailability("Deluxe Room"));

        // Update availability
        inventory.updateAvailability("Deluxe Room", 4);

        System.out.println("\nUpdated Inventory:");
        inventory.displayInventory();
    }
}