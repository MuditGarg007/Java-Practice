class Employee {
    String name;
    double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public void showDetails() {
        System.out.println("Name: " + name);
        System.out.println("Salary: $" + salary);
    }
}

class Manager extends Employee {
    String department;

    public Manager(String name, double salary, String department) {
        super(name, salary);
        this.department = department;
    }

    // Overriding showDetails method
    @Override
    public void showDetails() {
        super.showDetails();
        System.out.println("Department: " + department);
    }
}

public class Question11 {
    public static void main(String[] args) {
        System.out.println("--- Employee Details ---");
        Employee emp = new Employee("Alice", 50000);
        emp.showDetails();

        System.out.println("\n--- Manager Details ---");
        Manager mgr = new Manager("Bob", 80000, "IT");
        mgr.showDetails();
    }
}