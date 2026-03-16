/**
 * ==============================================================
 * MAIN CLASS - UseCase2PalindromeCheckerApp
 * ==============================================================
 *
 * UC2: Print a Hardcoded Palindrome Result
 *
 * Goal:
 * Display whether a hardcoded string is a palindrome.
 *
 * @author Developer
 * @version 1.0
 */

public class UseCase2PalindromeCheckerApp {

    public static void main(String[] args) {

        // Hardcoded string
        String word = "madam";

        // Reverse the string
        String reversed = "";

        for (int i = word.length() - 1; i >= 0; i--) {
            reversed = reversed + word.charAt(i);
        }

        // Check palindrome using if-else
        if (word.equals(reversed)) {
            System.out.println("The word \"" + word + "\" is a palindrome.");
        } else {
            System.out.println("The word \"" + word + "\" is not a palindrome.");
        }

        System.out.println("Program executed successfully.");
    }
}