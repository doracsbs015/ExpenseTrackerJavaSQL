package ExpenseTrackingPackage;
/*
public class TryCatchFinallyExample {
    public static void main(String[] args) {
        String testString = null; // This will cause a NullPointerException

        try {
            // Trying to access a method on a null object
            System.out.println("Length of the string: " + testString.length());
        } catch (NullPointerException e) {
            // Catch the NullPointerException
            System.out.println("Caught a NullPointerException: " + e.getMessage());
        } finally {
            // This block always executes
            System.out.println("This is the finally block. Cleanup can be done here.");
        }

        System.out.println("Program continues after the try-catch-finally block.");
    }
}
*/

import java.util.Scanner;

public class TryCatchFinallyExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your age meena: ");
        
        try {
            int age = scanner.nextInt();
            if (age < 18) {
                throw new Exception("Age must be 18 or above to register.");
            }
            System.out.println("You are eligible to register.");
        } catch (Exception e) {
            System.out.println("Exception caught: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}