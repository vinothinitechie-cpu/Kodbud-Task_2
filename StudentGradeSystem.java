import java.util.Scanner;

// Class representing a Student
class Student {
    String name;
    double[] marks = new double[3]; // Array to store marks for 3 subjects

    // Constructor to set student name
    Student(String name) {
        this.name = name;
    }

    // Method to input marks for 3 subjects
    void inputMarks(Scanner sc) {
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + ": ");
            marks[i] = sc.nextDouble();
        }
    }

    // Method to calculate average marks
    double average() {
        double sum = 0;
        for (double mark : marks) {
            sum += mark;
        }
        return sum / marks.length;
    }

    // Method to determine grade based on average
    String grade() {
        double avg = average();
        if (avg >= 80)
            return "A";
        else if (avg >= 60)
            return "B";
        else if (avg >= 40)
            return "C";
        else
            return "Fail";
    }

    // Method to display student report
    void report() {
        System.out.println("\n--- Student Report ---");
        System.out.println("Name: " + name);
        System.out.print("Marks: ");
        for (double mark : marks) {
            System.out.print(mark + " ");
        }
        System.out.printf("\nAverage: %.2f\n", average());
        System.out.println("Grade: " + grade());
    }
}

// Main class
public class StudentGradeSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input student name
        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        // Create Student object
        Student student = new Student(name);

        // Input marks and display report
        student.inputMarks(sc);
        student.report();

        sc.close();
    }
}


