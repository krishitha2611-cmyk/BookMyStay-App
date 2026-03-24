import java.util.*;

public class UseCase10BookingCancellation {

    public static void main(String[] args) {

        // Inventory (Room Type -> Available Count)
        Map<String, Integer> inventory = new HashMap<>();
        inventory.put("Single", 5);
        inventory.put("Double", 3);

        // Booking storage (Reservation ID -> Room Type)
        Map<String, String> bookings = new HashMap<>();
        bookings.put("R101", "Single"); // existing booking

        // Stack for rollback (store released room IDs)
        Stack<String> rollbackStack = new Stack<>();

        String cancelId = "R101"; // booking to cancel

        // Cancellation process
        if (bookings.containsKey(cancelId)) {

            String roomType = bookings.get(cancelId);

            // Push to rollback stack
            rollbackStack.push(cancelId);

            // Restore inventory
            inventory.put(roomType, inventory.get(roomType) + 1);

            // Remove booking
            bookings.remove(cancelId);

            System.out.println("Booking " + cancelId + " cancelled successfully!");

        } else {
            System.out.println("Error: Booking not found!");
        }

        // Display updated data
        System.out.println("Updated Inventory: " + inventory);
        System.out.println("Rollback Stack: " + rollbackStack);
    }
}