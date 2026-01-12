class BankAccount {
    String accountHolder; 
    double balance;      
    static double interestRate = 3.5; 

    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public void displayDetails() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: $ " + balance);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("-------------------------");
    }
    
    public static void changeInterestRate(double newRate) {
        interestRate = newRate;
    }
}

public class Question9 {
    public static void main(String[] args) {
        // Creating two bank account objects
        BankAccount ac1 = new BankAccount("Alice", 1000);
        BankAccount ac2 = new BankAccount("Bob", 2000);

        System.out.println("Initial State:");
        ac1.displayDetails();
        ac2.displayDetails();

        // Changing static variable
        System.out.println("Updating Interest Rate to 4.0% (affects all accounts)...");
        BankAccount.changeInterestRate(4.0); // Accessing static method via Class name

        // Changing non-static variable (only affects specific object)
        System.out.println("Depositing $500 to Alice's account...");
        ac1.balance += 500;

        System.out.println("\nFinal State:");
        ac1.displayDetails(); // Shows updated balance and new interest rate
        ac2.displayDetails(); // Shows old balance but NEW interest rate (shared)
    }
}