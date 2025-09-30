// File: ScrollableResultSetDemo.java
package scrollabledemo;

import java.util.ArrayList;
import java.util.List;

/**
 * Simulates Scrollable ResultSet without any SQL or external libraries.
 */
public class ScrollableResultSetDemo {
    static class Student {
        int id;
        String name;
        String dept;

        Student(int id, String name, String dept) {
            this.id = id;
            this.name = name;
            this.dept = dept;
        }
    }

    public static void main(String[] args) {
        System.out.println("------------------------------------------------");
        System.out.println(" SCROLLABLE RESULTSET DEMO (SIMULATED - NO SQL)");
        System.out.println("------------------------------------------------");

        // Step 1: Create a mock "result set" using ArrayList
        List<Student> students = new ArrayList<>();
        students.add(new Student(1, "Anitha", "CSE"));
        students.add(new Student(2, "Rajesh", "ECE"));
        students.add(new Student(3, "Meena", "IT"));
        students.add(new Student(4, "Surya", "MECH"));
        students.add(new Student(5, "Priya", "CIVIL"));

        // Step 2: Navigate forward
        System.out.println("\n=== Forward Navigation ===");
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            System.out.println(s.id + " | " + s.name + " | " + s.dept);
        }

        // Step 3: Navigate backward
        System.out.println("\n=== Backward Navigation ===");
        for (int i = students.size() - 1; i >= 0; i--) {
            Student s = students.get(i);
            System.out.println(s.id + " | " + s.name + " | " + s.dept);
        }

        // Step 4: First, Last, and Specific Record
        Student first = students.get(0);
        Student last = students.get(students.size() - 1);
        Student third = students.get(2);

        System.out.println("\nFirst Record → " + first.id + " | " + first.name);
        System.out.println("Last Record → " + last.id + " | " + last.name);
        System.out.println("3rd Record (Absolute Move) → " + third.id + " | " + third.name);

        System.out.println("\nTotal Number of Records: " + students.size());
        System.out.println("\nProgram executed successfully without SQL or RowSet!");
    }
}
