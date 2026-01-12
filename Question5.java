import java.util.Scanner;

public class Question5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String inputString;
        int choice;

        System.out.print("Enter a string: ");
        inputString = scanner.nextLine();

        do {
            System.out.println("\n--- String Operations Menu ---");
            System.out.println("1. Check Palindrome");
            System.out.println("2. Reverse String");
            System.out.println("3. Count Vowels and Consonants");
            System.out.println("4. Remove Duplicates");
            System.out.println("5. Enter New String");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    if (isPalindrome(inputString)) {
                        System.out.println("\"" + inputString + "\" is a Palindrome.");
                    } else {
                        System.out.println("\"" + inputString + "\" is NOT a Palindrome.");
                    }
                    break;
                case 2:
                    System.out.println("Reversed String: " + reverseString(inputString));
                    break;
                case 3:
                    countVowelsAndConsonants(inputString);
                    break;
                case 4:
                    System.out.println("String after removing duplicates: " + removeDuplicates(inputString));
                    break;
                case 5:
                    System.out.print("Enter a new string: ");
                    inputString = scanner.nextLine();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 6);
        
        scanner.close();
    }

    public static String reverseString(String str) {
        char[] chars = str.toCharArray();
        String reversed = "";
        for (int i = chars.length - 1; i >= 0; i--) {
            reversed += chars[i];
        }
        return reversed;
    }

    public static boolean isPalindrome(String str) {
        String reversed = reverseString(str);
        return str.equalsIgnoreCase(reversed);
    }

    public static void countVowelsAndConsonants(String str) {
        int vowels = 0, consonants = 0;
        String lowerStr = str.toLowerCase();

        for (int i = 0; i < lowerStr.length(); i++) {
            char ch = lowerStr.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
    }

    public static String removeDuplicates(String str) {
        String result = "";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (result.indexOf(ch) == -1) { 
                result += ch;
            }
        }
        return result;
    }
}