import java.util.Scanner; // Import the Scanner class to read user input

public class OddEvenChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a Scanner object

        // Prompt the user to enter a number
        System.out.print("Enter an integer: ");
        int number = scanner.nextInt(); // Read the integer input

        // Check if the number is even or odd using the modulo operator
        if (number % 2 == 0) {
            System.out.println(number + " is an even number.");
        } else {
            System.out.println(number + " is an odd number.");
        }

        scanner.close(); // Close the scanner to release resources
    }
}
