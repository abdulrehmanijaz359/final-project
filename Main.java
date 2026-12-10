import java.util.Random;
import java.util.Scanner;
import java.util.function.Consumer;

/** Menu based testbed for searching and sorting. */
public class Main {

    private static final Random random = new Random();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1": linearSearchChoice(); break;
                case "2": binarySearchChoice(); break;
                case "3": sortDemo("insertion", Sorting::insertionSort); break;
                case "4": sortDemo("quick", Sorting::quickSort); break;
                case "5": performanceChoice(); break;
                case "q":
                case "Q": running = false; break;
                default: System.out.println("Unknown choice."); break;
            }
        }
    }

    private static void printMenu() {
        System.out.println("Menu of Searching and Sorting Testbed.");
        System.out.println();
        System.out.println("1)   Linear searching");
        System.out.println("2)   Binary searching");
        System.out.println("3)   n^2 type of sorting");
        System.out.println("4)   n * log(n) type of sorting");
        System.out.println("5)   Sorting performance");
        System.out.println();
        System.out.println("q/Q) Quit");
        System.out.println();
        System.out.print("Your choice:  ");
    }

    // ---------- 1p and 2p: searching ----------

    private static int[] createSearchList() {
        int[] list = new int[10];
        for (int i = 0; i < list.length; i++) {
            list[i] = i;
        }
        return list;
    }

    private static void linearSearchChoice() {
        int[] list = createSearchList();
        int target = askInt("In the list are values 0, ..., 9; which value would you like to search with linear search? ");
        printFound(Searching.linearSearch(list, target));
    }

    private static void binarySearchChoice() {
        int[] list = createSearchList();
        int target = askInt("In the list are values 0, ..., 9; which value would you like to search with binary search? ");
        printFound(Searching.binarySearch(list, target));
    }

    private static void printFound(int index) {
        System.out.println();
        System.out.println(index >= 0 ? "Found" : "Not found");
        System.out.println();
    }

    /** Asks until the user gives a valid integer. */
    private static int askInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please give an integer.");
            }
        }
    }

    // ---------- 3p and 4p: sorting demo ----------

    private static void sortDemo(String name, Consumer<CountedLong[]> sorter) {
        CountedLong[] data = randomData(10, 200, -100);
        System.out.println();
        System.out.println("Data set before " + name + " sorting:");
        printData(data);
        sorter.accept(data);
        System.out.println();
        System.out.println("Data set after " + name + " sorting:");
        printData(data);
        System.out.println();
    }

    private static void printData(CountedLong[] data) {
        StringBuilder sb = new StringBuilder();
        for (CountedLong x : data) {
            sb.append(x).append(' ');
        }
        System.out.println(sb.toString().trim());
    }

    /** Creates 'size' random numbers in range [offset, offset + range). */
    private static CountedLong[] randomData(int size, int range, int offset) {
        CountedLong[] data = new CountedLong[size];
        for (int i = 0; i < size; i++) {
            data[i] = new CountedLong(random.nextInt(range) + offset);
        }
        return data;
    }

    // ---------- 5p: performance ----------

    private static final int BASE_N = 1000;   // n; sizes are n, 2n, ..., 10n

    private static void performanceChoice() {
        String[] names = {"bubbleSort", "insertionSort", "mergeSort", "quickSort", "selectionSort"};
        @SuppressWarnings("unchecked")
        Consumer<CountedLong[]>[] sorters = new Consumer[]{
                (Consumer<CountedLong[]>) Sorting::bubbleSort,
                (Consumer<CountedLong[]>) Sorting::insertionSort,
                (Consumer<CountedLong[]>) Sorting::mergeSort,
                (Consumer<CountedLong[]>) Sorting::quickSort,
                (Consumer<CountedLong[]>) Sorting::selectionSort};

        // header row with the data sizes
        StringBuilder header = new StringBuilder("\t");
        for (int k = 1; k <= 10; k++) {
            header.append('\t').append(k * BASE_N);
        }
        System.out.println();
        System.out.println(header);

        for (int s = 0; s < names.length; s++) {
            StringBuilder comparisons = new StringBuilder(names[s] + ",random,comparisons");
            StringBuilder millis = new StringBuilder(names[s] + ",random,ms");
            for (int k = 1; k <= 10; k++) {
                CountedLong[] data = randomData(k * BASE_N, 1_000_000, 0);
                CountedLong.resetCount();
                long start = System.nanoTime();
                sorters[s].accept(data);
                long elapsedMs = (System.nanoTime() - start) / 1_000_000;
                comparisons.append('\t').append(CountedLong.getCount());
                millis.append('\t').append(elapsedMs);
            }
            System.out.println(comparisons);
            System.out.println(millis);
        }
        System.out.println();
    }
}
