package studentsort;

import java.util.ArrayList;
import java.util.List;

/**
 * Demo app: creates 10 students, shows sorting by name and by rollno
 * using our own selection sort (no Collections.sort).
 */
public final class App {
    private App() {} // no instances

    public static void main(String[] args) {
        List<Student> students = new ArrayList<>(List.of(
            new Student(105, "Ava", "12 Lake Rd"),
            new Student(101, "Liam", "5 Oak St"),
            new Student(110, "Noah", "81 Pine Ave"),
            new Student(103, "Emma", "2 Maple Blvd"),
            new Student(108, "Olivia", "7 Cedar Ct"),
            new Student(102, "Sophia", "9 Birch Dr"),
            new Student(106, "James", "44 Elm St"),
            new Student(109, "Isabella", "18 Walnut Way"),
            new Student(104, "Mia", "3 Cherry Ln"),
            new Student(107, "Benjamin", "21 Poplar Pl")
        ));

        System.out.println("=== Original ===");
        students.forEach(System.out::println);

        // Sort by name
        List<Student> byName = new ArrayList<>(students);
        SelectionSort.sort(byName, new NameComparator());
        System.out.println("\n=== Sorted by name (selection sort) ===");
        byName.forEach(System.out::println);

        // Sort by rollno
        List<Student> byRoll = new ArrayList<>(students);
        SelectionSort.sort(byRoll, new RollNoComparator());
        System.out.println("\n=== Sorted by rollno (selection sort) ===");
        byRoll.forEach(System.out::println);
    }
}
