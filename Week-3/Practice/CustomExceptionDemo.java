
package practice;

import java.util.Scanner;

// Custom Exception Class
class InvalidAgeException extends Exception {

    InvalidAgeException(String message) {
        super(message);
    }
}

public class CustomExceptionDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter your age: ");
            int age = sc.nextInt();

            if (age < 0 || age > 120) {
                throw new InvalidAgeException(
                    "Invalid age! Age must be between 0 and 120."
                );
            }

            System.out.println("Valid age: " + age);
        }

        catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }

        catch (Exception e) {
            System.out.println("Please enter a valid number.");
        }

        sc.close();
    }
}
