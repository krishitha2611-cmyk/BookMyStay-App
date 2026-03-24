import java.util.*;

public class UseCase7AddOnServiceSelection {

    public static void main(String[] args) {

        // Map to store reservation ID and list of services
        Map<String, List<String>> serviceMap = new HashMap<>();

        // Map to store service cost
        Map<String, Integer> costMap = new HashMap<>();
        costMap.put("WiFi", 100);
        costMap.put("Breakfast", 200);
        costMap.put("Parking", 150);

        // Example reservation ID
        String reservationId = "R101";

        // List of selected services
        List<String> services = new ArrayList<>();
        services.add("WiFi");
        services.add("Breakfast");

        // Store services for reservation
        serviceMap.put(reservationId, services);

        // Calculate total cost
        int totalCost = 0;
        for (String s : services) {
            totalCost += costMap.get(s);
        }

        // Output
        System.out.println("Reservation ID: " + reservationId);
        System.out.println("Selected Services: " + services);
        System.out.println("Total Add-On Cost: " + totalCost);
    }
}