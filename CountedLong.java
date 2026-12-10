/**
 * Wraps one long value. Every compareTo call increments a single counter
 * that is shared by all objects, so we can count comparisons made by a sort.
 */
public class CountedLong implements Comparable<CountedLong> {
    private static long comparisonCount = 0;   // shared by all objects
    private final long value;

    public CountedLong(long value) {
        this.value = value;
    }

    public long getValue() {
        return value;
    }

    @Override
    public int compareTo(CountedLong other) {
        comparisonCount++;
        return Long.compare(this.value, other.value);
    }

    public static void resetCount() {
        comparisonCount = 0;
    }

    public static long getCount() {
        return comparisonCount;
    }

    @Override
    public String toString() {
        return Long.toString(value);
    }
}
