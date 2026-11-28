import java.util.HashMap;
import java.util.HashSet;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

/**
 * Week 4 - Task 6: Mini Java Project — Student Record Manager (25 Marks)
 * 
 * Objective: Build a comprehensive console-based Student Record Manager incorporating:
 * - Exception Handling (Custom Exceptions, InputMismatchException, bounds validation)
 * - Collections Framework (HashMap for O(1) Student ID storage and retrieval)
 * - HashSet (for tracking unique courses across all registered students)
 * - StringBuilder (for formatted reports, receipts, and table construction)
 */

// Custom Exception for Student Not Found
class StudentNotFoundException extends Exception {
    public StudentNotFoundException(String message) {
        super(message);
    }
}

// Custom Exception for Duplicate Student ID
class DuplicateStudentIdException extends Exception {
    public DuplicateStudentIdException(String message) {
        super(message);
    }
}

// Student Entity Class
class Student {
    private int studentId;
    private String studentName;
    private String course;
    private int age;

    public Student(int studentId, String studentName, String course, int age) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.course = course;
        this.age = age;
    }

    public int getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public String getCourse() { return course; }
    public int getAge() { return age; }

    // Using StringBuilder for structured student representation
    public String toFormattedString() {
        StringBuilder sb = new StringBuilder();
        sb.append("| ").append(String.format("%-10d", studentId))
          .append(" | ").append(String.format("%-18s", studentName))
          .append(" | ").append(String.format("%-22s", course))
          .append(" | ").append(String.format("%-4d", age))
          .append(" |");
        return sb.toString();
    }
}

public class Task6 {

    // HashMap to store student records (Key: Student ID, Value: Student object)
    private static Map<Integer, Student> studentDatabase = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Pre-populate with initial sample records
        seedInitialData();

        boolean running = true;

        while (running) {
            printMainMenu();
            int choice = -1;

            try {
                System.out.print("Enter your choice (1-6): ");
                choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        addStudentWorkflow();
                        break;
                    case 2:
                        viewStudentsWorkflow();
                        break;
                    case 3:
                        searchStudentWorkflow();
                        break;
                    case 4:
                        removeStudentWorkflow();
                        break;
                    case 5:
                        displayUniqueCoursesWorkflow();
                        break;
                    case 6:
                        running = false;
                        displayExitMessage();
                        break;
                    default:
                        System.out.println("\n[ERROR] Invalid choice (" + choice + "). Please choose an option between 1 and 6.\n");
                }
            } catch (InputMismatchException e) {
                System.out.println("\n[ERROR] InputMismatchException: Invalid menu input. Please enter numeric digits (1-6) only.\n");
                scanner.nextLine(); // Clear scanner buffer
            } catch (Exception e) {
                System.out.println("\n[ERROR] An unexpected error occurred: " + e.getMessage() + "\n");
            }
        }

        scanner.close();
    }

    // Displays the main menu using StringBuilder
    private static void printMainMenu() {
        StringBuilder menu = new StringBuilder();
        menu.append("\n===========================================\n")
            .append("       STUDENT RECORD MANAGER (WEEK 4)     \n")
            .append("===========================================\n")
            .append("1. Add Student\n")
            .append("2. View Students\n")
            .append("3. Search Student\n")
            .append("4. Remove Student\n")
            .append("5. Display Unique Courses\n")
            .append("6. Exit\n")
            .append("-------------------------------------------");
        System.out.println(menu.toString());
    }

    // 1. Add Student Workflow with Validation & Exception Handling
    private static void addStudentWorkflow() {
        System.out.println("\n--- [1] ADD NEW STUDENT RECORD ---");
        try {
            System.out.print("Enter Student ID (e.g., 106) : ");
            int id = scanner.nextInt();
            scanner.nextLine(); // consume newline

            // Validate duplicate ID using HashMap containsKey
            if (studentDatabase.containsKey(id)) {
                throw new DuplicateStudentIdException("Student ID " + id + " already exists in the system!");
            }

            System.out.print("Enter Student Name           : ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                throw new IllegalArgumentException("Student Name cannot be empty!");
            }

            System.out.print("Enter Course Name            : ");
            String course = scanner.nextLine().trim();
            if (course.isEmpty()) {
                throw new IllegalArgumentException("Course Name cannot be empty!");
            }

            System.out.print("Enter Student Age            : ");
            int age = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (age < 15 || age > 80) {
                throw new IllegalArgumentException("Student age must be between 15 and 80 years.");
            }

            // Create and store
            Student newStudent = new Student(id, name, course, age);
            studentDatabase.put(id, newStudent);

            System.out.println("\n[SUCCESS] Student '" + name + "' (ID: " + id + ") has been successfully registered!");

        } catch (InputMismatchException e) {
            System.out.println("\n[ERROR] InputMismatchException: Numeric value expected for ID and Age.");
            scanner.nextLine(); // Clear buffer
        } catch (DuplicateStudentIdException | IllegalArgumentException e) {
            System.out.println("\n[ERROR] " + e.getMessage());
        }
    }

    // 2. View Students Workflow using StringBuilder Table
    private static void viewStudentsWorkflow() {
        System.out.println("\n--- [2] ALL REGISTERED STUDENTS ---");
        if (studentDatabase.isEmpty()) {
            System.out.println("No student records currently found in the database.");
            return;
        }

        StringBuilder table = new StringBuilder();
        String border = "+------------+--------------------+------------------------+------+";
        table.append(border).append("\n")
             .append(String.format("| %-10s | %-18s | %-22s | %-4s |%n", "ID", "Name", "Course", "Age"))
             .append(border).append("\n");

        for (Student s : studentDatabase.values()) {
            table.append(s.toFormattedString()).append("\n");
        }
        table.append(border);
        System.out.println(table.toString());
        System.out.println("Total Registered Students: " + studentDatabase.size());
    }

    // 3. Search Student Workflow by ID
    private static void searchStudentWorkflow() {
        System.out.println("\n--- [3] SEARCH STUDENT BY ID ---");
        try {
            System.out.print("Enter Student ID to Search : ");
            int id = scanner.nextInt();
            scanner.nextLine();

            if (!studentDatabase.containsKey(id)) {
                throw new StudentNotFoundException("No record found matching Student ID: " + id);
            }

            Student found = studentDatabase.get(id);
            StringBuilder card = new StringBuilder();
            card.append("\n+---------------------------------------------+\n")
                .append("|             STUDENT PROFILE CARD            |\n")
                .append("+---------------------------------------------+\n")
                .append("| Student ID   : ").append(found.getStudentId()).append("\n")
                .append("| Name         : ").append(found.getStudentName()).append("\n")
                .append("| Course       : ").append(found.getCourse()).append("\n")
                .append("| Age          : ").append(found.getAge()).append(" years old\n")
                .append("+---------------------------------------------+");
            System.out.println(card.toString());

        } catch (InputMismatchException e) {
            System.out.println("\n[ERROR] InputMismatchException: Student ID must be an integer.");
            scanner.nextLine();
        } catch (StudentNotFoundException e) {
            System.out.println("\n[NOT FOUND] " + e.getMessage());
        }
    }

    // 4. Remove Student Workflow
    private static void removeStudentWorkflow() {
        System.out.println("\n--- [4] REMOVE STUDENT RECORD ---");
        try {
            System.out.print("Enter Student ID to Remove : ");
            int id = scanner.nextInt();
            scanner.nextLine();

            if (!studentDatabase.containsKey(id)) {
                throw new StudentNotFoundException("Cannot remove! Student ID " + id + " does not exist.");
            }

            Student removed = studentDatabase.remove(id);
            System.out.println("\n[CONFIRMATION] Successfully removed record:");
            System.out.println("ID: " + removed.getStudentId() + " | Name: " + removed.getStudentName() + " | Course: " + removed.getCourse());

        } catch (InputMismatchException e) {
            System.out.println("\n[ERROR] InputMismatchException: Student ID must be an integer.");
            scanner.nextLine();
        } catch (StudentNotFoundException e) {
            System.out.println("\n[FAILED] " + e.getMessage());
        }
    }

    // 5. Display Unique Courses Workflow using HashSet
    private static void displayUniqueCoursesWorkflow() {
        System.out.println("\n--- [5] UNIQUE ENROLLED COURSES (HASHSET) ---");
        if (studentDatabase.isEmpty()) {
            System.out.println("No course data available since the student database is empty.");
            return;
        }

        // Utilizing HashSet to filter unique courses from all registered students
        Set<String> uniqueCourses = new HashSet<>();
        for (Student s : studentDatabase.values()) {
            uniqueCourses.add(s.getCourse());
        }

        StringBuilder output = new StringBuilder();
        output.append("Total Unique Courses Found: ").append(uniqueCourses.size()).append("\n");
        output.append("-------------------------------------------\n");
        int count = 1;
        for (String c : uniqueCourses) {
            output.append("  [").append(count++).append("] ").append(c).append("\n");
        }
        output.append("-------------------------------------------");
        System.out.println(output.toString());
    }

    private static void displayExitMessage() {
        StringBuilder exitMsg = new StringBuilder();
        exitMsg.append("\n===========================================\n")
               .append("   Thank you for using Student Record Manager!  \n")
               .append("   Application terminated successfully.        \n")
               .append("===========================================\n");
        System.out.println(exitMsg.toString());
    }

    // Pre-populates initial records
    private static void seedInitialData() {
        studentDatabase.put(101, new Student(101, "Aadarsh", "Computer Science & Engg", 20));
        studentDatabase.put(102, new Student(102, "Priya Sharma", "Artificial Intelligence", 21));
        studentDatabase.put(103, new Student(103, "Rahul Verma", "Computer Science & Engg", 22));
        studentDatabase.put(104, new Student(104, "Neha Singh", "Cyber Security", 20));
        studentDatabase.put(105, new Student(105, "Vikas Sharma", "Artificial Intelligence", 21));
    }
}
