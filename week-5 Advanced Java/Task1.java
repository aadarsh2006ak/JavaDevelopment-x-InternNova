import studentmanagement.Student;

/**
 * Week 5 - Task 1: Packages — Organizing Java Code (15 Marks)
 *
 * Objective: Import the Student class from the custom 'studentmanagement' package,
 * instantiate Student objects outside the package, and display their details.
 *
 * Explanation of Packages:
 * 1. A package in Java is a namespace that organizes related classes and interfaces
 *    into a structured folder hierarchy.
 * 2. The 'package' keyword at the top of a file declares which package the class belongs to.
 * 3. The 'import' keyword allows external classes to access classes defined in another package.
 * 4. Packages prevent naming conflicts, improve maintainability, and provide access control.
 */
public class Task1 {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("       TASK 1: PACKAGES - STUDENT MANAGEMENT      ");
        System.out.println("==================================================");

        // Creating Student objects imported from the 'studentmanagement' package
        Student s1 = new Student(101, "Aadarsh", "B.Tech Computer Science & Engineering");
        Student s2 = new Student(102, "Priya Sharma", "B.Tech Artificial Intelligence");

        System.out.println("Displaying Student Details (Imported from 'studentmanagement'):");
        s1.displayInfo();
        s2.displayInfo();
        System.out.println("==================================================");
    }
}
