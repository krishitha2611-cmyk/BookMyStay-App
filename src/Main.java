import java.util.*;

// Custom Exception
class InvalidBookingException extends Exception {
    InvalidBookingException(String message) {
        super(message);
    }
}

public class UseCase9ErrorHandlingValidation {

    // Method to validate booking
    public static void validateBooking(String roomType, int rooms) throws InvalidBookingException {

        // Valid room types
        List<String> validRooms = Arrays.asList("Single", "Double", "Suite");

        // Check room type
        if (!validRooms.contains(roomType)) {
            throw new InvalidBookingException("Invalid Room Type!");
        }

        // Check room count
        if (rooms <= 0) {
            throw new InvalidBookingException("Room count must be greater than 0!");
        }

        // Check max limit (example)
        if (rooms > 5) {
            throw new InvalidBookingException("Cannot book more than 5 rooms!");
        }
    }

    public static void main(String[] args) {

        String roomType = "Deluxe";   // invalid input
        int rooms = 2;

        try {
            validateBooking(roomType, rooms);
            System.out.println("Booking Successful!");
        }
        catch (InvalidBookingException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Program continues safely...");
    }
}