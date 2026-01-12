import java.util.*;
import java.util.stream.Collectors;

class Student {
    String name;
    int marks;
    String grade;

    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
        this.grade = calculateGrade(marks);
    }

    private String calculateGrade(int marks) {
        if (marks >= 90) return "A";
        else if (marks >= 75) return "B";
        else if (marks >= 50) return "C";
        else return "D";
    }

    public int getMarks() {
        return marks;
    }

    public String getGrade() {
        return grade;
    }

    @Override
    public String toString() {
        return name + " (Marks: " + marks + ", Grade: " + grade + ")";
    }
}

public class Question4 {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
            new Student("Alice", 85),
            new Student("Bob", 60),
            new Student("Charlie", 92),
            new Student("David", 45),
            new Student("Eve", 78),
            new Student("Frank", 88)
        );

        System.out.println("All Students: " + students);

        // a. Filter students with marks > 75
        List<Student> highScorers = students.stream()
            .filter(s -> s.getMarks() > 75)
            .collect(Collectors.toList());
        
        System.out.println("\nStudents with marks > 75:");
        highScorers.forEach(System.out::println);

        // b. Find average marks
        double averageMarks = students.stream()
            .mapToInt(Student::getMarks)
            .average()
            .orElse(0.0);
        
        System.out.println("\nAverage Marks: " + averageMarks);

        // c. Group students by grade
        Map<String, List<Student>> studentsByGrade = students.stream()
            .collect(Collectors.groupingBy(Student::getGrade));
        
        System.out.println("\nStudents grouped by Grade:");
        studentsByGrade.forEach((grade, list) -> {
            System.out.println("Grade " + grade + ": " + list);
        });
    }
}