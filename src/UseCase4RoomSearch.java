/*
 ============================================================
 MAIN CLASS : UseCase4RoomSearch
 Demonstrates read-only room search
 ============================================================
*/

public class UseCase4RoomSearch {

    public static void main(String[] args) {

        // ----- Create Rooms -----
        Room singleRoom = new Room("Single", 1, 250, 1500.0);
        Room doubleRoom = new Room("Double", 2, 400, 2500.0);
        Room suiteRoom  = new Room("Suite", 3, 750, 5000.0);

        // ----- Initialize Inventory -----
        RoomInventory inventory = new RoomInventory();

        inventory.addRooms("Single", 5);
        inventory.addRooms("Double", 3);
        inventory.addRooms("Suite", 2);

        // ----- Search Service -----
        RoomSearchService searchService =
                new RoomSearchService();

        // READ ONLY SEARCH
        searchService.searchAvailableRooms(
                inventory,
                singleRoom,
                doubleRoom,
                suiteRoom);
    }
}