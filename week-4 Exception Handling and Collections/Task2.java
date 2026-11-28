import java.util.ArrayList;
import java.util.List;

/**
 * Week 4 - Task 2: Collections — Student Names (15 Marks)
 * 
 * Objective: Use a suitable Collection (ArrayList) to store at least 5 student names,
 * add, display, remove, search, and display the final collection.
 * 
 * Explanation of ArrayList Collection:
 * 1. ArrayList is part of the Java Collections Framework (java.util package).
 * 2. It implements the List interface and is backed by a dynamically resizing array.
 * 3. Unlike standard fixed-size arrays, an ArrayList grows and shrinks automatically.
 * 4. It maintains insertion order, permits duplicate elements, allows null values,
 *    and provides fast O(1) random access by index via get(index).
 */
public class Task2 {

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("        TASK 2: COLLECTIONS - STUDENT NAMES       ");
        System.out.println("==================================================");

        // 1. Creating an ArrayList of Strings to hold student names
        List<String> studentList = new ArrayList<>();

        // 2. Adding at least 5 student names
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

        // 3. Searching for a student in the collection
        System.out.println("\n2. SEARCHING IN COLLECTION:");
        System.out.println("--------------------------------------------------");
        String searchTarget1 = "Aadarsh";
        String searchTarget2 = "Rohan Das";

        checkAndDisplaySearch(studentList, searchTarget1);
        checkAndDisplaySearch(studentList, searchTarget2);

        // 4. Removing a student from the collection
        System.out.println("\n3. REMOVING A STUDENT:");
        System.out.println("--------------------------------------------------");
        String studentToRemove = "Rahul Verma";
        if (studentList.remove(studentToRemove)) {
            System.out.println("   [Success] '" + studentToRemove + "' has been successfully removed.");
        } else {
            System.out.println("   [Failed] '" + studentToRemove + "' was not found in the list.");
        }

        // 5. Displaying the final collection
        System.out.println("\n4. FINAL STUDENT COLLECTION (Size: " + studentList.size() + "):");
        System.out.println("--------------------------------------------------");
        for (int i = 0; i < studentList.size(); i++) {
            System.out.println("   [" + (i + 1) + "] " + studentList.get(i));
        }

        System.out.println("==================================================");
    }

    private static void checkAndDisplaySearch(List<String> list, String name) {
        if (list.contains(name)) {
            int position = list.indexOf(name) + 1;
            System.out.println("   Found   : '" + name + "' is present at position " + position + ".");
        } else {
            System.out.println("   Not Found: '" + name + "' is NOT in the student list.");
        }
    }
}
