package studentsort;

import java.util.Comparator;

/**
 * Comparator to sort Students by name (lexicographic, case-insensitive).
 */
public final class NameComparator implements Comparator<Student> {
    @Override
    public int compare(Student a, Student b) {
        return a.getName().compareToIgnoreCase(b.getName()); // why: friendlier ordering
    }
}

