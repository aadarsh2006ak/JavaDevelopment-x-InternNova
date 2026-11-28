import java.util.HashMap;
import java.util.Map;

/**
 * Week 4 - Task 4: HashMap — Student Records (15 Marks)
 * 
 * Objective: Store student records with Key: Student ID (Integer) and Value: Student Name (String),
 * add 5+ records, display all, search by ID, remove a record, and display updated records.
 * 
 * Explanation of HashMap:
 * 1. HashMap is a key-value data structure belonging to java.util that implements the Map interface.
 * 2. It stores elements as Entry<K, V> pairs and relies on the hashing technique (hashCode() & equals()).
 * 3. Key Characteristics:
 *    - Keys must be unique; assigning a new value to an existing key replaces its previous value.
 *    - Values can be duplicated.
 *    - It allows one null key and multiple null values.
 *    - Unordered: Does not guarantee any specific iteration order of keys or values.
 * 4. Performance: Provides average constant-time O(1) performance for basic operations like get() and put().
 */
public class Task4 {

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("         TASK 4: HASHMAP - STUDENT RECORDS        ");
        System.out.println("==================================================");

        // 1. Creating HashMap with Key: Student ID (Integer) and Value: Student Name (String)
        Map<Integer, String> studentRecords = new HashMap<>();

        // 2. Adding at least 5 student records
        studentRecords.put(101, "Aadarsh");
        studentRecords.put(102, "Priya Sharma");
        studentRecords.put(103, "Rahul Verma");
        studentRecords.put(104, "Neha Singh");
        studentRecords.put(105, "Vikas Sharma");

        // 3. Displaying all student records
        System.out.println("1. ALL STORED STUDENT RECORDS (Total: " + studentRecords.size() + "):");
        System.out.println("--------------------------------------------------");
        System.out.printf("   %-12s | %-20s%n", "Student ID", "Student Name");
        System.out.println("   -------------+---------------------");
        for (Map.Entry<Integer, String> entry : studentRecords.entrySet()) {
            System.out.printf("   %-12d | %-20s%n", entry.getKey(), entry.getValue());
        }

        // 4. Searching for student records by Student ID
        System.out.println("\n2. SEARCHING STUDENT RECORDS BY ID:");
        System.out.println("--------------------------------------------------");
        searchStudent(studentRecords, 101);
        searchStudent(studentRecords, 199);

        // 5. Removing a student record
        System.out.println("\n3. REMOVING STUDENT RECORD:");
        System.out.println("--------------------------------------------------");
        int removeId = 103;
        if (studentRecords.containsKey(removeId)) {
            String removedName = studentRecords.remove(removeId);
            System.out.println("   [Success] Removed Student ID " + removeId + " (" + removedName + ") from system.");
        } else {
            System.out.println("   [Failed] Student ID " + removeId + " does not exist.");
        }

        // 6. Displaying updated records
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
