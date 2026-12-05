import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Week 5 - Task 4: File Handling — Student Records (20 Marks)
 *
 * Objective: Create a text file, write student records (Student ID, Student Name,
 * Course, Marks) into it, read the records back from the file, and display them
 * in the console with proper exception handling.
 *
 * Explanation of File Handling:
 * 1. Java File Handling (java.io package) allows programs to store and retrieve
 *    persistent data on disk using streams and readers/writers.
 * 2. FileWriter / BufferedWriter write character data efficiently into text files.
 * 3. FileReader / BufferedReader read text line-by-line from files.
 * 4. Try-with-resources automatically closes file streams after execution, preventing
 *    resource leaks, while catch blocks handle IOException safely.
 */
public class Task4 {

    private static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("       TASK 4: FILE HANDLING - STUDENT RECORDS    ");
        System.out.println("==================================================");

        File file = new File(FILE_NAME);

        // 1. Create the file if it does not exist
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

        // 2. Write student records into the file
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

        // 3. Read student records from the file and display in console
        System.out.println("\n--------------------------------------------------");
        System.out.println("         READING CONTENTS FROM " + FILE_NAME);
        System.out.println("--------------------------------------------------");

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("[ERROR] Error while reading from file: " + e.getMessage());
        }

        System.out.println("==================================================");
    }
}
