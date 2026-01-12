import java.util.InputMismatchException;
import java.util.Scanner;

public class Question20 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter first integer (numerator): ");
            int num1 = scanner.nextInt();

            System.out.print("Enter second integer (denominator): ");
            int num2 = scanner.nextInt();

            int result = num1 / num2;
            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero. Please enter a non-zero denominator.");
        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input. Please enter valid integers only.");
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } finally {
            scanner.close();
            System.out.println("Program execution finished.");
        }
    }
}