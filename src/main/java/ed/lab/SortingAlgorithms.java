package ed.lab;

import java.util.Random;

public class SortingAlgorithms {

    public static <T extends Comparable<T>> void highPivotQuickSort(T[] array) {
        quickSort(array, 0, array.length - 1, PivotStrategy.HIGH);
    }

    public static <T extends Comparable<T>> void lowPivotQuickSort(T[] array) {
        quickSort(array, 0, array.length - 1, PivotStrategy.LOW);
    }

    public static <T extends Comparable<T>> void randomPivotQuickSort(T[] array) {
        quickSort(array, 0, array.length - 1, PivotStrategy.RANDOM);
    }

    /* ----------------- Implementación interna ----------------- */

    private enum PivotStrategy { HIGH, LOW, RANDOM }

    private static final Random RNG = new Random();

    private static <T extends Comparable<T>> void quickSort(T[] a, int lo, int hi, PivotStrategy s) {
        if (lo >= hi) return;

        int p = partition(a, lo, hi, s);
        quickSort(a, lo, p - 1, s);
        quickSort(a, p + 1, hi, s);
    }

    private static <T extends Comparable<T>> int partition(T[] a, int lo, int hi, PivotStrategy s) {
        int pivotIdx = switch (s) {
            case LOW    -> lo;                             // primer elemento
            case HIGH   -> hi;                             // último elemento
            case RANDOM -> lo + RNG.nextInt(hi - lo + 1);  // índice aleatorio
        };

        swap(a, pivotIdx, hi);             // coloca el pivote al final (Lomuto)
        T pivot = a[hi];
        int i = lo;                        // frontera de elementos <= pivot

        for (int j = lo; j < hi; j++) {
            if (a[j].compareTo(pivot) <= 0) {
                swap(a, i, j);
                i++;
            }
        }
        swap(a, i, hi);
        return i;
    }

    private static <T> void swap(T[] a, int i, int j) {
        T tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
    }
}
