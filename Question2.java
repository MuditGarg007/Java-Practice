import java.util.Scanner;

public class Question2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] matrix = new int[3][3];

        System.out.println("Enter elements for a 3x3 matrix:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Element [" + i + "][" + j + "]: ");
                matrix[i][j] = scanner.nextInt();
            }
        }

        System.out.println("\nThe Matrix is:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        int mainDiagonalSum = 0;
        int secondaryDiagonalSum = 0;

        for (int i = 0; i < 3; i++) {
            mainDiagonalSum += matrix[i][i]; 
            secondaryDiagonalSum += matrix[i][2 - i]; 
        }

        System.out.println("\nSum of Main Diagonal elements: " + mainDiagonalSum);
        System.out.println("Sum of Secondary Diagonal elements: " + secondaryDiagonalSum);
        
        scanner.close();
    }
}