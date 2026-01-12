import java.util.*;
import java.util.stream.Collectors;

class EmployeeObj {
    int id;
    String name;
    String department;
    double salary;

    public EmployeeObj(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public double getSalary() { return salary; }
    public String getDepartment() { return department; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Dept: " + department + ", Salary: $" + salary;
    }
}

public class Question18 {
    public static void main(String[] args) {
        List<EmployeeObj> employees = Arrays.asList(
            new EmployeeObj(1, "Alice", "IT", 60000),
            new EmployeeObj(2, "Bob", "HR", 45000),
            new EmployeeObj(3, "Charlie", "IT", 75000),
            new EmployeeObj(4, "David", "Finance", 55000),
            new EmployeeObj(5, "Eve", "IT", 48000),
            new EmployeeObj(6, "Frank", "HR", 52000),
            new EmployeeObj(7, "Oscar", "Finance", 90000)
        );

        System.out.println("--- a. Employees with Salary > 50,000 ---");
        employees.stream()
            .filter(e -> e.getSalary() > 50000)
            .forEach(System.out::println);

        System.out.println("\n--- b. Employees from 'IT' Department ---");
        employees.stream()
            .filter(e -> "IT".equals(e.getDepartment()))
            .forEach(System.out::println);

        System.out.println("\n--- c. Employees Sorted by Salary (Descending) ---");
        employees.stream()
            .sorted(Comparator.comparingDouble(EmployeeObj::getSalary).reversed())
            .forEach(System.out::println);

        System.out.println("\n--- d. Count of Employees with Names starting with a Vowel ---");
        long count = employees.stream()
            .filter(e -> {
                char firstChar = Character.toLowerCase(e.getName().charAt(0));
                return "aeiou".indexOf(firstChar) != -1;
            })
            .count();
        System.out.println("Count: " + count);
    }
}