# Week 4 Assignment: Exception Handling & Collections
**Course / Internship:** Java Programming Internship (InternNova)  
**Student Name:** Aadarsh  
**College Name:** Ganga Institute of Technology & Management  
**Branch:** Computer Science & Engineering  
**Google Drive Source Code Link:** [PASTE_YOUR_GOOGLE_DRIVE_FOLDER_LINK_HERE]  

---

## Task 1: Exception Handling — Safe Calculator (20 Marks)

### Objective
Create a calculator accepting two numbers to perform addition, subtraction, multiplication, division, and modulus. It must handle `ArithmeticException` (division by zero) and `InputMismatchException` (non-numeric input) gracefully with informative error messages without unexpected termination.

### Source Code (`Task1.java`)
```java
import java.util.InputMismatchException;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continueCalculating = true;

        System.out.println("==================================================");
        System.out.println("       TASK 1: EXCEPTION HANDLING SAFE CALCULATOR ");
        System.out.println("==================================================");

        while (continueCalculating) {
            try {
                System.out.print("\nEnter first integer number  : ");
                int num1 = scanner.nextInt();

                System.out.print("Enter second integer number : ");
                int num2 = scanner.nextInt();

                System.out.println("\nSelect an Operation:");
                System.out.println("1. Addition (+)  2. Subtraction (-)  3. Multiplication (*)");
                System.out.println("4. Division (/)  5. Modulus (%)      6. Perform All Operations");
                System.out.print("Enter your choice (1-6): ");
                int choice = scanner.nextInt();

                System.out.println("\n--------------------------------------------------");
                System.out.println("                CALCULATION RESULTS               ");
                System.out.println("--------------------------------------------------");

                switch (choice) {
                    case 1: System.out.println("Addition: " + num1 + " + " + num2 + " = " + (num1 + num2)); break;
                    case 2: System.out.println("Subtraction: " + num1 + " - " + num2 + " = " + (num1 - num2)); break;
                    case 3: System.out.println("Multiplication: " + num1 + " * " + num2 + " = " + (num1 * num2)); break;
                    case 4:
                        if (num2 == 0) throw new ArithmeticException("Division by zero is undefined! Denominator cannot be 0.");
                        System.out.println("Division: " + num1 + " / " + num2 + " = " + (num1 / num2));
                        break;
                    case 5:
                        if (num2 == 0) throw new ArithmeticException("Modulo by zero is undefined! Divisor cannot be 0.");
                        System.out.println("Modulus: " + num1 + " % " + num2 + " = " + (num1 % num2));
                        break;
                    case 6:
                        System.out.println("Addition       : " + num1 + " + " + num2 + " = " + (num1 + num2));
                        System.out.println("Subtraction    : " + num1 + " - " + num2 + " = " + (num1 - num2));
                        System.out.println("Multiplication : " + num1 + " * " + num2 + " = " + (num1 * num2));
                        if (num2 == 0) {
                            System.out.println("Division       : [Error] Division by zero is not permitted!");
                            System.out.println("Modulus        : [Error] Modulo by zero is not permitted!");
                        } else {
                            System.out.println("Division       : " + num1 + " / " + num2 + " = " + (num1 / num2));
                            System.out.println("Modulus        : " + num1 + " % " + num2 + " = " + (num1 % num2));
                        }
                        break;
                    default:
                        System.out.println("[Warning] Invalid choice! Please enter a number between 1 and 6.");
                }

            } catch (InputMismatchException e) {
                System.out.println("\n[ERROR] InputMismatchException Caught: Invalid input detected!");
                System.out.println("Reason : You entered non-numeric text. Please enter valid integer digits only.");
                scanner.nextLine();
            } catch (ArithmeticException e) {
                System.out.println("\n[ERROR] ArithmeticException Caught: " + e.getMessage());
                System.out.println("Reason : Division or Modulo by zero violates basic arithmetic principles.");
            } catch (Exception e) {
                System.out.println("\n[ERROR] Unexpected Exception Caught: " + e.getMessage());
            }

            System.out.print("\nDo you want to perform another calculation? (yes/no): ");
            String reply = scanner.next();
            if (reply.equalsIgnoreCase("no") || reply.equalsIgnoreCase("n")) {
                continueCalculating = false;
                System.out.println("\nThank you for using the Safe Calculator! Program ended safely.");
            }
        }
        scanner.close();
    }
}
```

### Outputs
#### 1. Successful Execution
```text
==================================================
       TASK 1: EXCEPTION HANDLING SAFE CALCULATOR 
==================================================
Enter first integer number  : 25
Enter second integer number : 4

Select an Operation:
1. Addition (+)  2. Subtraction (-)  3. Multiplication (*)
4. Division (/)  5. Modulus (%)      6. Perform All Operations
Enter your choice (1-6): 6

--------------------------------------------------
                CALCULATION RESULTS               
--------------------------------------------------
Addition       : 25 + 4 = 29
Subtraction    : 25 - 4 = 21
Multiplication : 25 * 4 = 100
Division       : 25 / 4 = 6
Modulus        : 25 % 4 = 1
```
*(Insert your terminal screenshot here)*

#### 2. Exception Handling (ArithmeticException & InputMismatchException)
```text
Enter first integer number  : 25
Enter second integer number : 0
Select an Operation: 4

--------------------------------------------------
                CALCULATION RESULTS               
--------------------------------------------------
[ERROR] ArithmeticException Caught: Division by zero is undefined! Denominator cannot be 0.
Reason : Division or Modulo by zero violates basic arithmetic principles.

Do you want to perform another calculation? (yes/no): yes

Enter first integer number  : abc
[ERROR] InputMismatchException Caught: Invalid input detected!
Reason : You entered non-numeric text. Please enter valid integer digits only.
```
*(Insert your terminal screenshot here)*

---

## Task 2: Collections — Student Names (15 Marks)

### Objective
Use an `ArrayList` collection to store at least 5 student names, add entries, display them, search for a student, remove an element, and print the final collection.

### Source Code (`Task2.java`)
```java
import java.util.ArrayList;
import java.util.List;

public class Task2 {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("        TASK 2: COLLECTIONS - STUDENT NAMES       ");
        System.out.println("==================================================");

        List<String> studentList = new ArrayList<>();
        studentList.add("Aadarsh");
        studentList.add("Priya Sharma");
        studentList.add("Rahul Verma");
        studentList.add("Neha Singh");
        studentList.add("Vikas Sharma");

        System.out.println("1. INITIAL LIST OF STUDENTS (Size: " + studentList.size() + "):");
        System.out.println("--------------------------------------------------");
        for (int i = 0; i < studentList.size(); i++) {
            System.out.println("   [" + (i + 1) + "] " + studentList.get(i));
        }

        System.out.println("\n2. SEARCHING IN COLLECTION:");
        System.out.println("--------------------------------------------------");
        checkAndDisplaySearch(studentList, "Aadarsh");
        checkAndDisplaySearch(studentList, "Rohan Das");

        System.out.println("\n3. REMOVING A STUDENT:");
        System.out.println("--------------------------------------------------");
        String studentToRemove = "Rahul Verma";
        if (studentList.remove(studentToRemove)) {
            System.out.println("   [Success] '" + studentToRemove + "' has been successfully removed.");
        } else {
            System.out.println("   [Failed] '" + studentToRemove + "' was not found in the list.");
        }

        System.out.println("\n4. FINAL STUDENT COLLECTION (Size: " + studentList.size() + "):");
        System.out.println("--------------------------------------------------");
        for (int i = 0; i < studentList.size(); i++) {
            System.out.println("   [" + (i + 1) + "] " + studentList.get(i));
        }
        System.out.println("==================================================");
    }

    private static void checkAndDisplaySearch(List<String> list, String name) {
        if (list.contains(name)) {
            System.out.println("   Found   : '" + name + "' is present at position " + (list.indexOf(name) + 1) + ".");
        } else {
            System.out.println("   Not Found: '" + name + "' is NOT in the student list.");
        }
    }
}
```

### Output
```text
==================================================
        TASK 2: COLLECTIONS - STUDENT NAMES       
==================================================
1. INITIAL LIST OF STUDENTS (Size: 5):
--------------------------------------------------
   [1] Aadarsh
   [2] Priya Sharma
   [3] Rahul Verma
   [4] Neha Singh
   [5] Vikas Sharma

2. SEARCHING IN COLLECTION:
--------------------------------------------------
   Found   : 'Aadarsh' is present at position 1.
   Not Found: 'Rohan Das' is NOT in the student list.

3. REMOVING A STUDENT:
--------------------------------------------------
   [Success] 'Rahul Verma' has been successfully removed.

4. FINAL STUDENT COLLECTION (Size: 4):
--------------------------------------------------
   [1] Aadarsh
   [2] Priya Sharma
   [3] Neha Singh
   [4] Vikas Sharma
==================================================
```
*(Insert your terminal screenshot here)*

### Brief Explanation of Collection Used (`ArrayList`)
`ArrayList` is an ordered, index-based collection implementing the `List` interface, backed by a dynamically resizing array. Unlike standard arrays with fixed capacity, an `ArrayList` expands automatically as new elements are added. It maintains insertion order, permits duplicate and null values, and provides efficient $O(1)$ random access time via index-based retrieval (`get(index)`).

---

## Task 3: HashSet — Unique Courses (15 Marks)

### Objective
Use a `HashSet` to store course names, insert 7+ entries including duplicates, demonstrate that duplicate entries are automatically discarded, and search for specific courses.

### Source Code (`Task3.java`)
```java
import java.util.HashSet;
import java.util.Set;

public class Task3 {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("          TASK 3: HASHSET - UNIQUE COURSES        ");
        System.out.println("==================================================");

        Set<String> courses = new HashSet<>();
        String[] courseEntries = {
            "Java Programming",
            "Data Structures & Algorithms",
            "Database Management Systems",
            "Full Stack Web Development",
            "Java Programming",              // Duplicate
            "Operating Systems & Linux",
            "Cloud Computing & DevOps",
            "Database Management Systems"    // Duplicate
        };

        System.out.println("1. ADDING 8 COURSE ENTRIES (WITH INTENTIONAL DUPLICATES):");
        System.out.println("--------------------------------------------------");
        for (int i = 0; i < courseEntries.length; i++) {
            String course = courseEntries[i];
            boolean isAdded = courses.add(course);
            if (isAdded) {
                System.out.printf("   Entry %d: Added   -> %s%n", (i + 1), course);
            } else {
                System.out.printf("   Entry %d: REJECTED -> %s (Duplicate detected!)%n", (i + 1), course);
            }
        }

        System.out.println("\n2. FINAL UNIQUE HASHSET CONTENTS (Count: " + courses.size() + "):");
        System.out.println("--------------------------------------------------");
        int index = 1;
        for (String c : courses) {
            System.out.println("   [" + index++ + "] " + c);
        }

        System.out.println("\n3. SEARCHING COURSES IN HASHSET:");
        System.out.println("--------------------------------------------------");
        searchCourse(courses, "Java Programming");
        searchCourse(courses, "Cyber Security & Ethical Hacking");
        System.out.println("==================================================");
    }

    private static void searchCourse(Set<String> set, String courseName) {
        if (set.contains(courseName)) {
            System.out.println("   [FOUND]     : '" + courseName + "' is enrolled in the curriculum.");
        } else {
            System.out.println("   [NOT FOUND] : '" + courseName + "' is not offered currently.");
        }
    }
}
```

### Output
```text
==================================================
          TASK 3: HASHSET - UNIQUE COURSES        
==================================================
1. ADDING 8 COURSE ENTRIES (WITH INTENTIONAL DUPLICATES):
--------------------------------------------------
   Entry 1: Added   -> Java Programming
   Entry 2: Added   -> Data Structures & Algorithms
   Entry 3: Added   -> Database Management Systems
   Entry 4: Added   -> Full Stack Web Development
   Entry 5: REJECTED -> Java Programming (Duplicate detected!)
   Entry 6: Added   -> Operating Systems & Linux
   Entry 7: Added   -> Cloud Computing & DevOps
   Entry 8: REJECTED -> Database Management Systems (Duplicate detected!)

2. FINAL UNIQUE HASHSET CONTENTS (Count: 6):
--------------------------------------------------
   [1] Data Structures & Algorithms
   [2] Database Management Systems
   [3] Full Stack Web Development
   [4] Cloud Computing & DevOps
   [5] Java Programming
   [6] Operating Systems & Linux

3. SEARCHING COURSES IN HASHSET:
--------------------------------------------------
   [FOUND]     : 'Java Programming' is enrolled in the curriculum.
   [NOT FOUND] : 'Cyber Security & Ethical Hacking' is not offered currently.
==================================================
```
*(Insert your terminal screenshot here)*

### Why `HashSet` Does Not Store Duplicate Values
`HashSet` is backed internally by a `HashMap`. When an element `e` is inserted via `add(e)`, it calls `map.put(e, PRESENT)`. The JVM computes `e.hashCode()` to locate the appropriate hash bucket. If an element already occupies that bucket, it performs an equality check using `equals()`. If `equals()` returns `true`, the duplicate entry is rejected and returns `false`, preventing duplicate values and offering average $O(1)$ lookup and insertion.

---

## Task 4: HashMap — Student Records (15 Marks)

### Objective
Use a `HashMap` to store student records (`Key: Student ID`, `Value: Student Name`), add 5+ records, display them, search by ID, remove a record, and print updated records.

### Source Code (`Task4.java`)
```java
import java.util.HashMap;
import java.util.Map;

public class Task4 {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("         TASK 4: HASHMAP - STUDENT RECORDS        ");
        System.out.println("==================================================");

        Map<Integer, String> studentRecords = new HashMap<>();
        studentRecords.put(101, "Aadarsh");
        studentRecords.put(102, "Priya Sharma");
        studentRecords.put(103, "Rahul Verma");
        studentRecords.put(104, "Neha Singh");
        studentRecords.put(105, "Vikas Sharma");

        System.out.println("1. ALL STORED STUDENT RECORDS (Total: " + studentRecords.size() + "):");
        System.out.println("--------------------------------------------------");
        System.out.printf("   %-12s | %-20s%n", "Student ID", "Student Name");
        System.out.println("   -------------+---------------------");
        for (Map.Entry<Integer, String> entry : studentRecords.entrySet()) {
            System.out.printf("   %-12d | %-20s%n", entry.getKey(), entry.getValue());
        }

        System.out.println("\n2. SEARCHING STUDENT RECORDS BY ID:");
        System.out.println("--------------------------------------------------");
        searchStudent(studentRecords, 101);
        searchStudent(studentRecords, 199);

        System.out.println("\n3. REMOVING STUDENT RECORD:");
        System.out.println("--------------------------------------------------");
        int removeId = 103;
        if (studentRecords.containsKey(removeId)) {
            String removedName = studentRecords.remove(removeId);
            System.out.println("   [Success] Removed Student ID " + removeId + " (" + removedName + ") from system.");
        } else {
            System.out.println("   [Failed] Student ID " + removeId + " does not exist.");
        }

        System.out.println("\n4. UPDATED STUDENT RECORDS (Total: " + studentRecords.size() + "):");
        System.out.println("--------------------------------------------------");
        System.out.printf("   %-12s | %-20s%n", "Student ID", "Student Name");
        System.out.println("   -------------+---------------------");
        for (Map.Entry<Integer, String> entry : studentRecords.entrySet()) {
            System.out.printf("   %-12d | %-20s%n", entry.getKey(), entry.getValue());
        }
        System.out.println("==================================================");
    }

    private static void searchStudent(Map<Integer, String> map, int id) {
        if (map.containsKey(id)) {
            System.out.println("   [FOUND]     : Student ID " + id + " belongs to -> " + map.get(id));
        } else {
            System.out.println("   [NOT FOUND] : No student record found for ID " + id);
        }
    }
}
```

### Output
```text
==================================================
         TASK 4: HASHMAP - STUDENT RECORDS        
==================================================
1. ALL STORED STUDENT RECORDS (Total: 5):
--------------------------------------------------
   Student ID   | Student Name        
   -------------+---------------------
   101          | Aadarsh             
   102          | Priya Sharma        
   103          | Rahul Verma         
   104          | Neha Singh          
   105          | Vikas Sharma        

2. SEARCHING STUDENT RECORDS BY ID:
--------------------------------------------------
   [FOUND]     : Student ID 101 belongs to -> Aadarsh
   [NOT FOUND] : No student record found for ID 199

3. REMOVING STUDENT RECORD:
--------------------------------------------------
   [Success] Removed Student ID 103 (Rahul Verma) from system.

4. UPDATED STUDENT RECORDS (Total: 4):
--------------------------------------------------
   Student ID   | Student Name        
   -------------+---------------------
   101          | Aadarsh             
   102          | Priya Sharma        
   104          | Neha Singh          
   105          | Vikas Sharma        
==================================================
```
*(Insert your terminal screenshot here)*

### Brief Explanation of `HashMap`
`HashMap` stores data as key-value pairs (`Map.Entry<K, V>`). Each unique key maps to a corresponding value. Hashing is used to store and retrieve values in average constant time $O(1)$. Keys are strictly unique—inserting an existing key overwrites the old value, while values can be duplicated. It permits one `null` key and multiple `null` values and does not guarantee insertion order.

---

## Task 5: StringBuilder — Text Manipulation (10 Marks)

### Objective
Demonstrate string manipulation operations (`append`, `insert`, `replace`, `reverse`) using `StringBuilder` and explain its performance advantages.

### Source Code (`Task5.java`)
```java
public class Task5 {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("      TASK 5: STRINGBUILDER TEXT MANIPULATION     ");
        System.out.println("==================================================");

        StringBuilder sb = new StringBuilder("Java Programming");
        System.out.println("1. Initial StringBuilder      : \"" + sb + "\" (Length: " + sb.length() + ")");

        sb.append(" is powerful");
        System.out.println("2. After append()             : \"" + sb + "\"");

        sb.insert(0, "Enterprise ");
        System.out.println("3. After insert(0, ...)       : \"" + sb + "\"");

        int startIndex = sb.indexOf("powerful");
        int endIndex = startIndex + "powerful".length();
        sb.replace(startIndex, endIndex, "industry-standard");
        System.out.println("4. After replace()            : \"" + sb + "\"");

        StringBuilder reversed = new StringBuilder(sb);
        reversed.reverse();
        System.out.println("5. After reverse()            : \"" + reversed + "\"");

        System.out.println("\n--------------------------------------------------");
        System.out.println("SUMMARY OF COMPLETED STRINGBUILDER OPERATIONS:");
        System.out.println("--------------------------------------------------");
        System.out.println("Original Base String : Java Programming");
        System.out.println("Manipulated String   : " + sb);
        System.out.println("Reversed Result      : " + reversed);
        System.out.println("==================================================");
    }
}
```

### Output
```text
==================================================
      TASK 5: STRINGBUILDER TEXT MANIPULATION     
==================================================
1. Initial StringBuilder      : "Java Programming" (Length: 16)
2. After append()             : "Java Programming is powerful"
3. After insert(0, ...)       : "Enterprise Java Programming is powerful"
4. After replace()            : "Enterprise Java Programming is industry-standard"
5. After reverse()            : "dradnats-yrtsudni si gnimmargorP avaJ esirpretnE"

--------------------------------------------------
SUMMARY OF COMPLETED STRINGBUILDER OPERATIONS:
--------------------------------------------------
Original Base String : Java Programming
Manipulated String   : Enterprise Java Programming is industry-standard
Reversed Result      : dradnats-yrtsudni si gnimmargorP avaJ esirpretnE
==================================================
```
*(Insert your terminal screenshot here)*

### Brief Explanation of `StringBuilder`
Unlike the standard `String` class which is immutable (every modification allocates a new object in the String Constant Pool), `StringBuilder` is mutable. It provides a resizable buffer that modifies character sequences in-place without generating garbage collection overhead. Since it is unsynchronized (non-thread-safe), it executes operations significantly faster than `StringBuffer`.

---

## Task 6: Mini Java Project — Student Record Manager (25 Marks)

### Objective
Construct an interactive console-based Student Record Manager incorporating **Exception Handling**, **Collections**, **HashSet**, **HashMap**, and **StringBuilder** seamlessly into an enterprise-style architecture.

### Source Code (`Task6.java`)
```java
import java.util.HashMap;
import java.util.HashSet;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

class StudentNotFoundException extends Exception {
    public StudentNotFoundException(String message) { super(message); }
}

class DuplicateStudentIdException extends Exception {
    public DuplicateStudentIdException(String message) { super(message); }
}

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
    private static Map<Integer, Student> studentDatabase = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        seedInitialData();
        boolean running = true;

        while (running) {
            printMainMenu();
            int choice = -1;
            try {
                System.out.print("Enter your choice (1-6): ");
                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1: addStudentWorkflow(); break;
                    case 2: viewStudentsWorkflow(); break;
                    case 3: searchStudentWorkflow(); break;
                    case 4: removeStudentWorkflow(); break;
                    case 5: displayUniqueCoursesWorkflow(); break;
                    case 6: running = false; displayExitMessage(); break;
                    default: System.out.println("\n[ERROR] Invalid choice (" + choice + "). Please enter 1-6.\n");
                }
            } catch (InputMismatchException e) {
                System.out.println("\n[ERROR] InputMismatchException: Invalid menu input. Please enter digits (1-6) only.\n");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("\n[ERROR] An unexpected error occurred: " + e.getMessage() + "\n");
            }
        }
        scanner.close();
    }

    private static void printMainMenu() {
        StringBuilder menu = new StringBuilder();
        menu.append("\n===========================================\n")
            .append("       STUDENT RECORD MANAGER (WEEK 4)     \n")
            .append("===========================================\n")
            .append("1. Add Student\n2. View Students\n3. Search Student\n4. Remove Student\n5. Display Unique Courses\n6. Exit\n")
            .append("-------------------------------------------");
        System.out.println(menu.toString());
    }

    private static void addStudentWorkflow() {
        System.out.println("\n--- [1] ADD NEW STUDENT RECORD ---");
        try {
            System.out.print("Enter Student ID (e.g., 106) : ");
            int id = scanner.nextInt();
            scanner.nextLine();

            if (studentDatabase.containsKey(id)) throw new DuplicateStudentIdException("Student ID " + id + " already exists!");

            System.out.print("Enter Student Name           : ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) throw new IllegalArgumentException("Student Name cannot be empty!");

            System.out.print("Enter Course Name            : ");
            String course = scanner.nextLine().trim();
            if (course.isEmpty()) throw new IllegalArgumentException("Course Name cannot be empty!");

            System.out.print("Enter Student Age            : ");
            int age = scanner.nextInt();
            scanner.nextLine();

            if (age < 15 || age > 80) throw new IllegalArgumentException("Student age must be between 15 and 80 years.");

            studentDatabase.put(id, new Student(id, name, course, age));
            System.out.println("\n[SUCCESS] Student '" + name + "' (ID: " + id + ") registered successfully!");

        } catch (InputMismatchException e) {
            System.out.println("\n[ERROR] InputMismatchException: Numeric value expected for ID and Age.");
            scanner.nextLine();
        } catch (DuplicateStudentIdException | IllegalArgumentException e) {
            System.out.println("\n[ERROR] " + e.getMessage());
        }
    }

    private static void viewStudentsWorkflow() {
        System.out.println("\n--- [2] ALL REGISTERED STUDENTS ---");
        if (studentDatabase.isEmpty()) { System.out.println("No records found."); return; }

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

    private static void searchStudentWorkflow() {
        System.out.println("\n--- [3] SEARCH STUDENT BY ID ---");
        try {
            System.out.print("Enter Student ID to Search : ");
            int id = scanner.nextInt();
            scanner.nextLine();

            if (!studentDatabase.containsKey(id)) throw new StudentNotFoundException("No record found matching Student ID: " + id);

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

    private static void removeStudentWorkflow() {
        System.out.println("\n--- [4] REMOVE STUDENT RECORD ---");
        try {
            System.out.print("Enter Student ID to Remove : ");
            int id = scanner.nextInt();
            scanner.nextLine();

            if (!studentDatabase.containsKey(id)) throw new StudentNotFoundException("Cannot remove! Student ID " + id + " does not exist.");

            Student removed = studentDatabase.remove(id);
            System.out.println("\n[CONFIRMATION] Successfully removed record: ID " + removed.getStudentId() + " (" + removed.getStudentName() + ")");
        } catch (InputMismatchException e) {
            System.out.println("\n[ERROR] InputMismatchException: Student ID must be an integer.");
            scanner.nextLine();
        } catch (StudentNotFoundException e) {
            System.out.println("\n[FAILED] " + e.getMessage());
        }
    }

    private static void displayUniqueCoursesWorkflow() {
        System.out.println("\n--- [5] UNIQUE ENROLLED COURSES (HASHSET) ---");
        if (studentDatabase.isEmpty()) { System.out.println("No course data available."); return; }

        Set<String> uniqueCourses = new HashSet<>();
        for (Student s : studentDatabase.values()) {
            uniqueCourses.add(s.getCourse());
        }

        StringBuilder output = new StringBuilder();
        output.append("Total Unique Courses Found: ").append(uniqueCourses.size()).append("\n")
              .append("-------------------------------------------\n");
        int count = 1;
        for (String c : uniqueCourses) {
            output.append("  [").append(count++).append("] ").append(c).append("\n");
        }
        output.append("-------------------------------------------");
        System.out.println(output.toString());
    }

    private static void displayExitMessage() {
        System.out.println("\n===========================================\n   Thank you for using Student Record Manager!  \n   Application terminated successfully.        \n===========================================\n");
    }

    private static void seedInitialData() {
        studentDatabase.put(101, new Student(101, "Aadarsh", "Computer Science & Engg", 20));
        studentDatabase.put(102, new Student(102, "Priya Sharma", "Artificial Intelligence", 21));
        studentDatabase.put(103, new Student(103, "Rahul Verma", "Computer Science & Engg", 22));
        studentDatabase.put(104, new Student(104, "Neha Singh", "Cyber Security", 20));
        studentDatabase.put(105, new Student(105, "Vikas Sharma", "Artificial Intelligence", 21));
    }
}
```

### Output
```text
===========================================
       STUDENT RECORD MANAGER (WEEK 4)     
===========================================
1. Add Student
2. View Students
3. Search Student
4. Remove Student
5. Display Unique Courses
6. Exit
-------------------------------------------
Enter your choice (1-6): 2

--- [2] ALL REGISTERED STUDENTS ---
+------------+--------------------+------------------------+------+
| ID         | Name               | Course                 | Age  |
+------------+--------------------+------------------------+------+
| 101        | Aadarsh            | Computer Science & Engg| 20   |
| 102        | Priya Sharma       | Artificial Intelligence| 21   |
| 103        | Rahul Verma        | Computer Science & Engg| 22   |
| 104        | Neha Singh         | Cyber Security         | 20   |
| 105        | Vikas Sharma       | Artificial Intelligence| 21   |
+------------+--------------------+------------------------+------+
Total Registered Students: 5

Enter your choice (1-6): 5
--- [5] UNIQUE ENROLLED COURSES (HASHSET) ---
Total Unique Courses Found: 3
-------------------------------------------
  [1] Cyber Security
  [2] Computer Science & Engg
  [3] Artificial Intelligence
-------------------------------------------
```
*(Insert your terminal screenshot here)*

### Summary of Week 4 Concepts Demonstrated in Mini Project
1. **Exception Handling:** Custom `StudentNotFoundException` and `DuplicateStudentIdException`, alongside `InputMismatchException` and `IllegalArgumentException`, guarding against invalid inputs and maintaining uninterrupted application uptime.
2. **HashMap:** Guarantees unique student IDs and delivers instantaneous $O(1)$ lookup, update, and deletion operations.
3. **HashSet:** Gathers student courses and automatically filters out redundant entries, presenting only unique course offerings.
4. **StringBuilder:** Dynamically constructs the interactive menu, structured tabular records, and formatted student profile cards with zero object recreation overhead.
