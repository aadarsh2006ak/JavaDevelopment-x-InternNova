package studentmanagement;

/**
 * Week 5 - Task 1: Packages — Student Class inside 'studentmanagement' package
 *
 * Objective: Encapsulate Student details inside a custom package so it can be
 * imported and reused by classes outside the package.
 */
public class Student {
    private int studentId;
    private String studentName;
    private String course;

    public Student(int studentId, String studentName, String course) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.course = course;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getCourse() {
        return course;
    }

    public void displayInfo() {
        System.out.println("--------------------------------------------------");
        System.out.println("Student ID   : " + studentId);
        System.out.println("Student Name : " + studentName);
        System.out.println("Course       : " + course);
    }
}
