class Calculator {
    
    // Overloaded add method for two integers
    public int add(int a, int b) {
        System.out.println("Adding integers:");
        return a + b;
    }

    // Overloaded add method for two floats
    public float add(float a, float b) {
        System.out.println("Adding floats:");
        return a + b;
    }

    // Overloaded add method for an array of integers (calculates sum)
    public int add(int[] numbers) {
        System.out.println("Adding array elements:");
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return sum;
    }
}

public class Question10 {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        // Adding integers
        int intSum = calc.add(10, 20);
        System.out.println("Sum: " + intSum + "\n");

        // Adding floats
        float floatSum = calc.add(10.5f, 20.3f);
        System.out.println("Sum: " + floatSum + "\n");

        // Adding array elements
        int[] nums = {1, 2, 3, 4, 5};
        int arraySum = calc.add(nums);
        System.out.println("Sum: " + arraySum + "\n");
    }
}