class StudentObj {
    String name;
    int rollNumber;
    double marks;

    public StudentObj(String name, int rollNumber, double marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    public String computeGrade() {
        if (marks >= 90) return "A";
        else if (marks >= 75) return "B";
        else if (marks >= 50) return "C";
        else if (marks >= 35) return "D";
        else return "F";
    }

    public void displayDetails() {
        System.out.println("-------------------------");
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + computeGrade());
        System.out.println("-------------------------");
    }
}

public class Question6 {
    public static void main(String[] args) {
        StudentObj s1 = new StudentObj("John Doe", 101, 85.5);
        StudentObj s2 = new StudentObj("Jane Smith", 102, 92.0);
        StudentObj s3 = new StudentObj("Mike Johnson", 103, 45.0);

        System.out.println("Student Details:");
        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();
    }
}