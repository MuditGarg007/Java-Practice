interface Payable {
    double getPaymentAmount();
}

class Invoice implements Payable {
    String partNumber;
    String partDescription;
    int quantity;
    double pricePerItem;

    public Invoice(String partNumber, String partDescription, int quantity, double pricePerItem) {
        this.partNumber = partNumber;
        this.partDescription = partDescription;
        this.quantity = quantity;
        this.pricePerItem = pricePerItem;
    }

    @Override
    public double getPaymentAmount() {
        return quantity * pricePerItem;
    }

    @Override
    public String toString() {
        return "Invoice: " + partDescription + " (" + quantity + " x $" + pricePerItem + ")";
    }
}

class SalariedEmployee implements Payable {
    String name;
    double weeklySalary;

    public SalariedEmployee(String name, double weeklySalary) {
        this.name = name;
        this.weeklySalary = weeklySalary;
    }

    @Override
    public double getPaymentAmount() {
        return weeklySalary;
    }

    @Override
    public String toString() {
        return "Salaried Employee: " + name;
    }
}

public class Question16 {
    public static void main(String[] args) {
        Payable[] payables = new Payable[2];
        payables[0] = new Invoice("01234", "Hammer", 2, 15.00);
        payables[1] = new SalariedEmployee("John Doe", 800.00);

        for (Payable p : payables) {
            System.out.println(p.toString() + " Payment Due: $" + p.getPaymentAmount());
        }
    }
}