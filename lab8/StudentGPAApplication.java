import java.util.Scanner;

// Custom Exception Class
class InvalidGradeException extends Exception {
    public InvalidGradeException(String message) {
        super(message);
    }
}

// Student Class
class Student {
    private String name;
    private double[] grades;

    public Student(String name, double[] grades) {
        this.name = name;
        this.grades = grades;
    }

    public double calculateGPA() throws InvalidGradeException {
        if (grades.length == 0) {
            throw new InvalidGradeException("No grades provided.");
        }

        double total = 0;
        for (double grade : grades) {
            if (grade < 0.0 || grade > 4.0) {
                throw new InvalidGradeException("Invalid grade: " + grade + ". Grades must be between 0.0 and 4.0.");
            }
            total += grade;
        }
        return total / grades.length;
    }
}

// Main Class
public class StudentGPAApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter number of grades: ");
        int numGrades = scanner.nextInt();
        double[] grades = new double[numGrades];
        
        System.out.println("Enter grades (0.0 - 4.0): ");
        for (int i = 0; i < numGrades; i++) {
            grades[i] = scanner.nextDouble();
        }

        Student student = new Student(name, grades);
        
        try {
            double gpa = student.calculateGPA();
            System.out.println("GPA of " + name + ": " + gpa);
        } catch (InvalidGradeException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}