package studentsort;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/**
 * Selection sort utility implemented from scratch (no Collections.sort).
 * In-place, O(n^2), stable=false.
 */
public final class SelectionSort {
    private SelectionSort() {} // utility

    public static <T> void sort(List<T> list, Comparator<? super T> cmp) {
        Objects.requireNonNull(list, "list");
        Objects.requireNonNull(cmp, "comparator");

        for (int i = 0; i < list.size() - 1; i++) {
            int min = i;
            for (int j = i + 1; j < list.size(); j++) {
                if (cmp.compare(list.get(j), list.get(min)) < 0) min = j;
            }
            if (min != i) swap(list, i, min);
        }
    }

    private static <T> void swap(List<T> list, int i, int j) {
        T tmp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, tmp);
    }
}
