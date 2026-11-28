/**
 * Week 4 - Task 5: StringBuilder — Text Manipulation (10 Marks)
 * 
 * Objective: Demonstrate string manipulation methods (append, insert, replace, reverse)
 * using StringBuilder and explain its mutable advantages over immutable String.
 * 
 * Explanation of StringBuilder:
 * 1. Mutability: Unlike String objects which are immutable (any modification creates a new object
 *    in the String Constant Pool), StringBuilder represents a mutable sequence of characters.
 * 2. Memory Efficiency & Speed: Modifications occur directly in the existing memory buffer,
 *    eliminating garbage collection overhead and intermediate object allocation.
 * 3. Non-Synchronized: StringBuilder is not thread-safe, making it significantly faster than StringBuffer 
 *    in single-threaded applications.
 * 4. Commonly Used Methods: append(), insert(), replace(), delete(), and reverse().
 */
public class Task5 {

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("      TASK 5: STRINGBUILDER TEXT MANIPULATION     ");
        System.out.println("==================================================");

        // 1. Create a string using StringBuilder
        StringBuilder sb = new StringBuilder("Java Programming");
        System.out.println("1. Initial StringBuilder      : \"" + sb + "\" (Length: " + sb.length() + ")");

        // 2. Append additional text
        sb.append(" is powerful");
        System.out.println("2. After append()             : \"" + sb + "\"");

        // 3. Insert text at a specific position (index 0)
        sb.insert(0, "Enterprise ");
        System.out.println("3. After insert(0, ...)       : \"" + sb + "\"");

        // 4. Replace a portion of the text
        // Replacing "powerful" with "industry-standard"
        int startIndex = sb.indexOf("powerful");
        int endIndex = startIndex + "powerful".length();
        sb.replace(startIndex, endIndex, "industry-standard");
        System.out.println("4. After replace()            : \"" + sb + "\"");

        // 5. Reverse the final string
        StringBuilder reversed = new StringBuilder(sb); // Copy for demonstration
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
