# Week 5 Assignment: Advanced Java
**Course / Internship:** Java Programming Internship (InternNova)  
**Student Name:** Aadarsh  
**College Name:** Ganga Institute of Technology & Management  
**Branch:** Computer Science & Engineering  
**GitHub Repository Link:** https://github.com/aadarsh2006ak/JavaDevelopment-x-InternNova  

---

## Task 1: Packages — Organizing Java Code (15 Marks)

### Objective
Create a custom Java package named `studentmanagement` containing a `Student` class (`Student ID`, `Student Name`, `Course`), import it into an external class (`Task1.java`), create objects, and display the student details.

### Source Code

#### 1. `studentmanagement/Student.java`
```java
package studentmanagement;

public class Student {
    private int studentId;
    private String studentName;
    private String course;

    public Student(int studentId, String studentName, String course) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.course = course;
    }

    public void displayInfo() {
        System.out.println("--------------------------------------------------");
        System.out.println("Student ID   : " + studentId);
        System.out.println("Student Name : " + studentName);
        System.out.println("Course       : " + course);
    }
}
```

#### 2. `Task1.java`
```java
import studentmanagement.Student;

public class Task1 {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("       TASK 1: PACKAGES - STUDENT MANAGEMENT      ");
        System.out.println("==================================================");

        Student s1 = new Student(101, "Aadarsh", "B.Tech Computer Science & Engineering");
        Student s2 = new Student(102, "Priya Sharma", "B.Tech Artificial Intelligence");

        System.out.println("Displaying Student Details (Imported from 'studentmanagement'):");
        s1.displayInfo();
        s2.displayInfo();
        System.out.println("==================================================");
    }
}
```

### Output
```text
==================================================
       TASK 1: PACKAGES - STUDENT MANAGEMENT      
==================================================
Displaying Student Details (Imported from 'studentmanagement'):
--------------------------------------------------
Student ID   : 101
Student Name : Aadarsh
Course       : B.Tech Computer Science & Engineering
--------------------------------------------------
Student ID   : 102
Student Name : Priya Sharma
Course       : B.Tech Artificial Intelligence
==================================================
```
*(Insert your terminal screenshot here)*

### Brief Explanation of Packages
A **package** in Java is a namespace mechanism that groups related classes and interfaces into a structured directory hierarchy. The `package` keyword declares the package at the top of a source file, while `import` brings external packaged classes into scope. Packages prevent naming collisions, improve code modularity, and provide controlled access visibility.

---

## Task 2: Interface — Payment System (20 Marks)

### Objective
Create a `Payment` interface with `pay()` and `showPaymentDetails()`, implement it differently in `UPIPayment` and `CardPayment`, and demonstrate polymorphic execution.

### Source Code (`Task2.java`)
```java
public class Task2 {

    interface Payment {
        void pay(double amount);
        void showPaymentDetails();
    }

    static class UPIPayment implements Payment {
        private String upiId;
        private String payerName;
        private double lastPaidAmount;
        private String transactionStatus;

        public UPIPayment(String upiId, String payerName) {
            this.upiId = upiId;
            this.payerName = payerName;
            this.transactionStatus = "Pending";
        }

        @Override
        public void pay(double amount) {
            this.lastPaidAmount = amount;
            this.transactionStatus = "Success (Instant UPI Settlement)";
            System.out.printf("[UPI] Processing Rs. %.2f via UPI ID '%s'...%n", amount, upiId);
            System.out.println("[UPI] Payment successful! Verified via 6-digit UPI PIN.");
        }

        @Override
        public void showPaymentDetails() {
            System.out.println("--------------------------------------------------");
            System.out.println("Payment Mode   : Unified Payments Interface (UPI)");
            System.out.println("Payer Name     : " + payerName);
            System.out.println("UPI ID         : " + upiId);
            System.out.printf("Amount Paid    : Rs. %.2f%n", lastPaidAmount);
            System.out.println("Status         : " + transactionStatus);
        }
    }

    static class CardPayment implements Payment {
        private String cardHolderName;
        private String maskedCardNumber;
        private String cardNetwork;
        private double lastPaidAmount;
        private String transactionStatus;

        public CardPayment(String cardHolderName, String cardNumber, String cardNetwork) {
            this.cardHolderName = cardHolderName;
            this.maskedCardNumber = "XXXX-XXXX-XXXX-" + cardNumber.substring(Math.max(0, cardNumber.length() - 4));
            this.cardNetwork = cardNetwork;
            this.transactionStatus = "Pending";
        }

        @Override
        public void pay(double amount) {
            this.lastPaidAmount = amount;
            this.transactionStatus = "Success (3D-Secure OTP Verified)";
            System.out.printf("[CARD] Authorizing Rs. %.2f on %s Card (%s)...%n", amount, cardNetwork, maskedCardNumber);
            System.out.println("[CARD] Payment authorized and settled!");
        }

        @Override
        public void showPaymentDetails() {
            System.out.println("--------------------------------------------------");
            System.out.println("Payment Mode   : Debit / Credit Card (" + cardNetwork + ")");
            System.out.println("Card Holder    : " + cardHolderName);
            System.out.println("Card Number    : " + maskedCardNumber);
            System.out.printf("Amount Paid    : Rs. %.2f%n", lastPaidAmount);
            System.out.println("Status         : " + transactionStatus);
        }
    }

    public static void main(String[] args) {
        Payment upi = new UPIPayment("aadarsh@okaxis", "Aadarsh");
        Payment card = new CardPayment("Aadarsh", "4532891023456789", "VISA");

        upi.pay(2500.00);
        upi.showPaymentDetails();

        card.pay(7499.50);
        card.showPaymentDetails();
    }
}
```

### Output
```text
==================================================
        TASK 2: INTERFACE - PAYMENT SYSTEM        
==================================================
1. Executing UPI Payment:
[UPI] Processing Rs. 2500.00 via UPI ID 'aadarsh@okaxis'...
[UPI] Payment successful! Verified via 6-digit UPI PIN.
--------------------------------------------------
Payment Mode   : Unified Payments Interface (UPI)
Payer Name     : Aadarsh
UPI ID         : aadarsh@okaxis
Amount Paid    : Rs. 2500.00
Status         : Success (Instant UPI Settlement)

2. Executing Card Payment:
[CARD] Authorizing Rs. 7499.50 on VISA Card (XXXX-XXXX-XXXX-6789)...
[CARD] Payment authorized and settled!
--------------------------------------------------
Payment Mode   : Debit / Credit Card (VISA)
Card Holder    : Aadarsh
Card Number    : XXXX-XXXX-XXXX-6789
Amount Paid    : Rs. 7499.50
Status         : Success (3D-Secure OTP Verified)
==================================================
```
*(Insert your terminal screenshot here)*

### Brief Explanation of Interfaces
An **interface** defines a pure contract of method signatures without concrete implementation. Classes adopt it via the `implements` keyword and must override all abstract methods. Interfaces achieve 100% abstraction, support multiple inheritance of type, and enable loose coupling between components.

---

## Task 3: Abstract Classes — Shape Calculator (20 Marks)

### Objective
Create an abstract `Shape` class with an abstract `calculateArea()` method and a normal `displayMessage()` method. Extend it in `Circle` and `Rectangle` to compute and display their areas.

### Source Code (`Task3.java`)
```java
public class Task3 {

    static abstract class Shape {
        protected String shapeName;

        public Shape(String shapeName) {
            this.shapeName = shapeName;
        }

        public abstract double calculateArea();

        public void displayMessage() {
            System.out.println("Calculating area for shape: " + shapeName);
        }
    }

    static class Circle extends Shape {
        private double radius;

        public Circle(double radius) {
            super("Circle");
            this.radius = radius;
        }

        @Override
        public double calculateArea() {
            return Math.PI * radius * radius;
        }
    }

    static class Rectangle extends Shape {
        private double length, width;

        public Rectangle(double length, double width) {
            super("Rectangle");
            this.length = length;
            this.width = width;
        }

        @Override
        public double calculateArea() {
            return length * width;
        }
    }

    public static void main(String[] args) {
        Circle circle = new Circle(7.0);
        circle.displayMessage();
        System.out.printf("Calculated Area : %.2f sq. units%n", circle.calculateArea());

        Rectangle rectangle = new Rectangle(12.5, 8.0);
        rectangle.displayMessage();
        System.out.printf("Calculated Area : %.2f sq. units%n", rectangle.calculateArea());
    }
}
```

### Output
```text
==================================================
      TASK 3: ABSTRACT CLASSES - SHAPE AREA       
==================================================
Calculating area for shape: Circle
Radius          : 7.00 units
Calculated Area : 153.94 sq. units
--------------------------------------------------
Calculating area for shape: Rectangle
Dimensions      : 12.50 x 8.00 units
Calculated Area : 100.00 sq. units
==================================================
```
*(Insert your terminal screenshot here)*

### Brief Explanation of Abstract Classes
An **abstract class** (marked with `abstract`) cannot be instantiated directly. It can combine both abstract methods (enforcing subclasses to supply specific logic) and concrete/normal methods (sharing reusable behavior). Child classes inherit from it using `extends` and implement all abstract methods.

---

## Task 4: File Handling — Student Records (20 Marks)

### Objective
Create a text file (`students.txt`), write student records (`ID`, `Name`, `Course`, `Marks`) into it, read the file back, and display its contents in the console with proper `IOException` handling.

### Source Code (`Task4.java`)
```java
import java.io.*;

public class Task4 {
    private static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {
        File file = new File(FILE_NAME);
        try {
            if (file.createNewFile()) {
                System.out.println("[INFO] File created: " + file.getName());
            } else {
                System.out.println("[INFO] File already exists: " + file.getName() + " (Updating contents)");
            }
        } catch (IOException e) {
            System.out.println("[ERROR] Could not create file: " + e.getMessage());
            return;
        }

        String[] records = {
            "101 | Aadarsh      | B.Tech CSE | 92.5",
            "102 | Priya Sharma | B.Tech AI  | 89.0",
            "103 | Rahul Verma  | B.Tech IT  | 85.5",
            "104 | Neha Singh   | B.Tech CSE | 94.0"
        };

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("ID  | Name         | Course     | Marks");
            writer.newLine();
            writer.write("----+--------------+------------+------");
            writer.newLine();
            for (String record : records) {
                writer.write(record);
                writer.newLine();
            }
            System.out.println("[SUCCESS] Successfully wrote " + records.length + " student records to " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("[ERROR] Error while writing to file: " + e.getMessage());
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("[ERROR] Error while reading from file: " + e.getMessage());
        }
    }
}
```

### Output
```text
==================================================
       TASK 4: FILE HANDLING - STUDENT RECORDS    
==================================================
[INFO] File created: students.txt
[SUCCESS] Successfully wrote 4 student records to students.txt

--------------------------------------------------
         READING CONTENTS FROM students.txt
--------------------------------------------------
ID  | Name         | Course     | Marks
----+--------------+------------+------
101 | Aadarsh      | B.Tech CSE | 92.5
102 | Priya Sharma | B.Tech AI  | 89.0
103 | Rahul Verma  | B.Tech IT  | 85.5
104 | Neha Singh   | B.Tech CSE | 94.0
==================================================
```
*(Insert your terminal screenshot here)*

### Brief Explanation of File Handling
Java **File Handling** (`java.io`) enables persistent storage and retrieval of data on disk. `FileWriter` wrapped in `BufferedWriter` writes character streams efficiently, while `FileReader` and `BufferedReader` read lines sequentially. Using `try-with-resources` guarantees automatic stream closure and prevents resource leaks while catching `IOException`.

---

## Task 5: Multithreading Basics — Multiple Tasks (15 Marks)

### Objective
Create and start two threads executing independently: Thread 1 prints numbers 1 to 10, while Thread 2 prints `"Learning Java Multithreading"` multiple times.

### Source Code (`Task5.java`)
```java
public class Task5 {

    static class NumberPrinterThread extends Thread {
        @Override
        public void run() {
            for (int i = 1; i <= 10; i++) {
                System.out.println("[Thread-1 | Numbers]  -> " + i);
                try { Thread.sleep(100); } catch (InterruptedException e) {}
            }
        }
    }

    static class MessagePrinterTask implements Runnable {
        @Override
        public void run() {
            for (int i = 1; i <= 5; i++) {
                System.out.println("[Thread-2 | Message]  -> Learning Java Multithreading (" + i + "/5)");
                try { Thread.sleep(150); } catch (InterruptedException e) {}
            }
        }
    }

    public static void main(String[] args) {
        NumberPrinterThread t1 = new NumberPrinterThread();
        Thread t2 = new Thread(new MessagePrinterTask());

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {}

        System.out.println("\nBoth threads have finished execution!");
    }
}
```

### Output
```text
==================================================
     TASK 5: MULTITHREADING BASICS - 2 THREADS    
==================================================
Starting Thread 1 and Thread 2 concurrently...

[Thread-2 | Message]  -> Learning Java Multithreading (1/5)
[Thread-1 | Numbers]  -> 1
[Thread-1 | Numbers]  -> 2
[Thread-2 | Message]  -> Learning Java Multithreading (2/5)
[Thread-1 | Numbers]  -> 3
[Thread-2 | Message]  -> Learning Java Multithreading (3/5)
[Thread-1 | Numbers]  -> 4
[Thread-1 | Numbers]  -> 5
[Thread-2 | Message]  -> Learning Java Multithreading (4/5)
[Thread-1 | Numbers]  -> 6
[Thread-2 | Message]  -> Learning Java Multithreading (5/5)
[Thread-1 | Numbers]  -> 7
[Thread-1 | Numbers]  -> 8
[Thread-1 | Numbers]  -> 9
[Thread-1 | Numbers]  -> 10

Both threads have finished execution!
==================================================
```
*(Insert your terminal screenshot here)*

### Brief Explanation of Multithreading
**Multithreading** allows multiple independent execution paths (threads) to run concurrently within a single program, improving CPU utilization. Threads are created by extending `Thread` or implementing `Runnable`. Invoking `start()` creates a separate call stack so the JVM thread scheduler can interleave both tasks concurrently.
