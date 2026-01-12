import java.util.Scanner;

@FunctionalInterface
interface Operation {
    int perform(int a, int b);
}

public class Question19 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        Operation add = (a, b) -> a + b;
        Operation sub = (a, b) -> a - b;
        Operation mul = (a, b) -> a * b;
        Operation div = (a, b) -> (b != 0) ? a / b : 0; 

        while (true) {
            System.out.println("\n--- Calculator Menu (Lambda) ---");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            
            int choice = scanner.nextInt();
            if (choice == 5) break;

            System.out.print("Enter first number: ");
            int num1 = scanner.nextInt();
            System.out.print("Enter second number: ");
            int num2 = scanner.nextInt();

            int result = 0;
            boolean valid = true;

            switch (choice) {
                case 1: result = add.perform(num1, num2); break;
                case 2: result = sub.perform(num1, num2); break;
                case 3: result = mul.perform(num1, num2); break;
                case 4: 
                    if (num2 == 0) {
                        System.out.println("Error: Division by zero.");
                        valid = false;
                    } else {
                        result = div.perform(num1, num2);
                    }
                    break;
                default:
                    System.out.println("Invalid choice.");
                    valid = false;
            }

            if (valid) {
                System.out.println("Result: " + result);
            }
        }
        scanner.close();
    }
}