import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Week 4 - Task 1: Exception Handling — Safe Calculator (20 Marks)
 * 
 * Objective: Create a calculator handling ArithmeticException (division by zero)
 * and InputMismatchException (invalid non-numeric inputs) without crashing.
 * 
 * Explanation of Exception Handling:
 * 1. Exception Handling is a mechanism to handle runtime errors so that the normal flow
 *    of the application can be maintained.
 * 2. try block: Encloses code that might throw an exception.
 * 3. catch block: Catches and handles specific exceptions.
 * 4. ArithmeticException: Thrown when an exceptional arithmetic condition occurs (e.g., integer division by zero).
 * 5. InputMismatchException: Thrown by Scanner when the retrieved token does not match the expected type.
 */
public class Task1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continueCalculating = true;

        System.out.println("==================================================");
        System.out.println("       TASK 1: EXCEPTION HANDLING SAFE CALCULATOR ");
        System.out.println("==================================================");

        while (continueCalculating) {
            try {
                System.out.print("\nEnter first integer number  : ");
                int num1 = scanner.nextInt();

                System.out.print("Enter second integer number : ");
                int num2 = scanner.nextInt();

                System.out.println("\nSelect an Operation:");
                System.out.println("1. Addition (+)");
                System.out.println("2. Subtraction (-)");
                System.out.println("3. Multiplication (*)");
                System.out.println("4. Division (/)");
                System.out.println("5. Modulus (%)");
                System.out.println("6. Perform All Operations");
                System.out.print("Enter your choice (1-6): ");
                int choice = scanner.nextInt();

                System.out.println("\n--------------------------------------------------");
                System.out.println("                CALCULATION RESULTS               ");
                System.out.println("--------------------------------------------------");

                switch (choice) {
                    case 1:
                        System.out.println("Addition: " + num1 + " + " + num2 + " = " + (num1 + num2));
                        break;
                    case 2:
                        System.out.println("Subtraction: " + num1 + " - " + num2 + " = " + (num1 - num2));
                        break;
                    case 3:
                        System.out.println("Multiplication: " + num1 + " * " + num2 + " = " + (num1 * num2));
                        break;
                    case 4:
                        if (num2 == 0) {
                            throw new ArithmeticException("Division by zero is undefined! Denominator cannot be 0.");
                        }
                        System.out.println("Division: " + num1 + " / " + num2 + " = " + (num1 / num2));
                        break;
                    case 5:
                        if (num2 == 0) {
                            throw new ArithmeticException("Modulo by zero is undefined! Divisor cannot be 0.");
                        }
                        System.out.println("Modulus: " + num1 + " % " + num2 + " = " + (num1 % num2));
                        break;
                    case 6:
                        System.out.println("Addition       : " + num1 + " + " + num2 + " = " + (num1 + num2));
                        System.out.println("Subtraction    : " + num1 + " - " + num2 + " = " + (num1 - num2));
                        System.out.println("Multiplication : " + num1 + " * " + num2 + " = " + (num1 * num2));
                        if (num2 == 0) {
                            System.out.println("Division       : [Error] Division by zero is not permitted!");
                            System.out.println("Modulus        : [Error] Modulo by zero is not permitted!");
                        } else {
                            System.out.println("Division       : " + num1 + " / " + num2 + " = " + (num1 / num2));
                            System.out.println("Modulus        : " + num1 + " % " + num2 + " = " + (num1 % num2));
                        }
                        break;
                    default:
                        System.out.println("[Warning] Invalid choice! Please enter a number between 1 and 6.");
                }

            } catch (InputMismatchException e) {
                System.out.println("\n[ERROR] InputMismatchException Caught: Invalid input detected!");
                System.out.println("Reason : You entered non-numeric text. Please enter valid integer digits only.");
                scanner.nextLine(); // Clear scanner buffer to prevent infinite loop
            } catch (ArithmeticException e) {
                System.out.println("\n[ERROR] ArithmeticException Caught: " + e.getMessage());
                System.out.println("Reason : Division or Modulo by zero violates basic arithmetic principles.");
            } catch (Exception e) {
                System.out.println("\n[ERROR] Unexpected Exception Caught: " + e.getMessage());
            }

            System.out.print("\nDo you want to perform another calculation? (yes/no): ");
            String reply = scanner.next();
            if (reply.equalsIgnoreCase("no") || reply.equalsIgnoreCase("n")) {
                continueCalculating = false;
                System.out.println("\nThank you for using the Safe Calculator! Program ended safely.");
            }
        }

        scanner.close();
    }
}
