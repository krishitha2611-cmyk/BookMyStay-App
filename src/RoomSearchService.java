import java.util.Map;

/*
 ============================================================
 CLASS : RoomSearchService
 Use Case 4 - Room Search & Availability Check
 ============================================================
*/

public class RoomSearchService {

    // Displays only available rooms (READ ONLY)
    public void searchAvailableRooms(
            RoomInventory inventory,
            Room singleRoom,
            Room doubleRoom,
            Room suiteRoom) {

        Map<String, Integer> availability =
                inventory.getRoomAvailability();

        System.out.println("\nRoom Search");

        // -------- Single Room --------
        if (availability.get("Single") > 0) {
            System.out.println("\nSingle Room:");
            displayRoom(singleRoom,
                    availability.get("Single"));
        }

        // -------- Double Room --------
        if (availability.get("Double") > 0) {
            System.out.println("\nDouble Room:");
            displayRoom(doubleRoom,
                    availability.get("Double"));
        }

        // -------- Suite Room --------
        if (availability.get("Suite") > 0) {
            System.out.println("\nSuite Room:");
            displayRoom(suiteRoom,
                    availability.get("Suite"));
        }
    }

    // Helper method
    private void displayRoom(Room room, int available) {

        System.out.println("Beds: " + room.getBeds());
        System.out.println("Size: " + room.getSize() + " sqft");
        System.out.println("Price per night: " + room.getPrice());
        System.out.println("Available: " + available);
    }
}