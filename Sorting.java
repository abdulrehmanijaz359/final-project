/**
 * Sorting algorithms working on CountedLong arrays, so that all
 * comparisons are counted through CountedLong.compareTo.
 * O(n^2):       bubble, insertion, selection
 * O(n log n):   merge, quick
 */
public class Sorting {

    public static void bubbleSort(CountedLong[] a) {
        for (int end = a.length - 1; end > 0; end--) {
            boolean swapped = false;
            for (int i = 0; i < end; i++) {
                if (a[i].compareTo(a[i + 1]) > 0) {
                    swap(a, i, i + 1);
                    swapped = true;
                }
            }
            if (!swapped) {
                return; // already sorted
            }
        }
    }

    public static void insertionSort(CountedLong[] a) {
        for (int i = 1; i < a.length; i++) {
            CountedLong key = a[i];
            int j = i - 1;
            while (j >= 0 && a[j].compareTo(key) > 0) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }
    }

    public static void selectionSort(CountedLong[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j].compareTo(a[min]) < 0) {
                    min = j;
                }
            }
            swap(a, i, min);
        }
    }

    public static void mergeSort(CountedLong[] a) {
        CountedLong[] temp = new CountedLong[a.length];
        mergeSort(a, temp, 0, a.length - 1);
    }

    private static void mergeSort(CountedLong[] a, CountedLong[] temp, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = (left + right) / 2;
        mergeSort(a, temp, left, mid);
        mergeSort(a, temp, mid + 1, right);
        merge(a, temp, left, mid, right);
    }

    private static void merge(CountedLong[] a, CountedLong[] temp, int left, int mid, int right) {
        int i = left, j = mid + 1, k = left;
        while (i <= mid && j <= right) {
            if (a[i].compareTo(a[j]) <= 0) {
                temp[k++] = a[i++];
            } else {
                temp[k++] = a[j++];
            }
        }
        while (i <= mid) {
            temp[k++] = a[i++];
        }
        while (j <= right) {
            temp[k++] = a[j++];
        }
        for (k = left; k <= right; k++) {
            a[k] = temp[k];
        }
    }

    public static void quickSort(CountedLong[] a) {
        quickSort(a, 0, a.length - 1);
    }

    private static void quickSort(CountedLong[] a, int low, int high) {
        if (low >= high) {
            return;
        }
        int p = partition(a, low, high);
        quickSort(a, low, p - 1);
        quickSort(a, p + 1, high);
    }

    /** Lomuto partition with the middle element as pivot. */
    private static int partition(CountedLong[] a, int low, int high) {
        swap(a, (low + high) / 2, high);   // move pivot to the end
        CountedLong pivot = a[high];
        int store = low;
        for (int i = low; i < high; i++) {
            if (a[i].compareTo(pivot) < 0) {
                swap(a, i, store);
                store++;
            }
        }
        swap(a, store, high);
        return store;
    }

    private static void swap(CountedLong[] a, int i, int j) {
        CountedLong t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}
