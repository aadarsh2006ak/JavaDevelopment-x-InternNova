import java.util.HashSet;
import java.util.Set;

/**
 * Week 4 - Task 3: HashSet — Unique Courses (15 Marks)
 * 
 * Objective: Store course names using HashSet, add 7+ entries including duplicates,
 * demonstrate duplicate rejection, and search for specific courses.
 * 
 * Explanation of why HashSet does not store duplicates:
 * 1. HashSet implements the Set interface and is backed internally by a HashMap instance.
 * 2. When an element 'e' is added via set.add(e), HashSet places 'e' as a key in the internal HashMap 
 *    (with a dummy constant Object as the value): map.put(e, PRESENT) == null.
 * 3. Hashing Mechanism:
 *    - Java calculates e.hashCode() to determine the hash bucket.
 *    - If another object with the same hash code exists in that bucket, Java compares them 
 *      using the equals() method.
 *    - If equals() returns true, the duplicate key is rejected and not added.
 * 4. Hence, HashSet guarantees element uniqueness and provides average O(1) time complexity 
 *    for add(), remove(), and contains() operations.
 */
public class Task3 {

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("          TASK 3: HASHSET - UNIQUE COURSES        ");
        System.out.println("==================================================");

        // Creating a HashSet of Strings
        Set<String> courses = new HashSet<>();

        // Array containing course entries (including deliberate duplicates)
        String[] courseEntries = {
            "Java Programming",
            "Data Structures & Algorithms",
            "Database Management Systems",
            "Full Stack Web Development",
            "Java Programming",              // Duplicate 1
            "Operating Systems & Linux",
            "Cloud Computing & DevOps",
            "Database Management Systems"    // Duplicate 2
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

        // Display the final HashSet
        System.out.println("\n2. FINAL UNIQUE HASHSET CONTENTS (Count: " + courses.size() + "):");
        System.out.println("--------------------------------------------------");
        int index = 1;
        for (String c : courses) {
            System.out.println("   [" + index++ + "] " + c);
        }

        // Search operations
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
