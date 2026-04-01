import java.util.*;

public class AccountIdLookup {

    // Linear search: return first occurrence index and comparisons count
    public static int linearFirstOccurrence(String[] logs, String target, Counter cmp) {
        for (int i = 0; i < logs.length; i++) {
            cmp.increment();
            if (logs[i].equals(target)) return i;
        }
        return -1;
    }

    // Linear search: return last occurrence index and comparisons count
    public static int linearLastOccurrence(String[] logs, String target, Counter cmp) {
        for (int i = logs.length - 1; i >= 0; i--) {
            cmp.increment();
            if (logs[i].equals(target)) return i;
        }
        return -1;
    }

    // Binary search: returns one index of target (any), comparisons counted
    public static int binarySearch(String[] logs, String target, Counter cmp) {
        int low = 0, high = logs.length - 1;
        while (low <= high) {
            cmp.increment();
            int mid = low + (high - low) / 2;
            int cmpRes = logs[mid].compareTo(target);
            if (cmpRes == 0) {
                return mid;
            } else if (cmpRes < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    // Count occurrences of target in sorted logs given one index where target found
    public static int countOccurrences(String[] logs, String target, int index) {
        if (index == -1) return 0;
        int count = 1;
        // Count left side
        int left = index - 1;
        while (left >= 0 && logs[left].equals(target)) {
            count++;
            left--;
        }
        // Count right side
        int right = index + 1;
        while (right < logs.length && logs[right].equals(target)) {
            count++;
            right++;
        }
        return count;
    }

    // Utility to print results
    public static void printLinearResult(String target, int index, int comparisons, boolean first) {
        String which = first ? "first" : "last";
        if (index != -1) {
            System.out.printf("Linear %s occurrence of %s: index %d (%d comparisons)%n",
                    which, target, index, comparisons);
        } else {
            System.out.printf("Linear %s occurrence of %s: not found (%d comparisons)%n",
                    which, target, comparisons);
        }
    }

    public static void printBinaryResult(String target, int index, int comparisons, int count) {
        if (index != -1) {
            System.out.printf("Binary search %s: index %d (%d comparisons), count=%d%n",
                    target, index, comparisons, count);
        } else {
            System.out.printf("Binary search %s: not found (%d comparisons)%n", target, comparisons);
        }
    }

    public static void main(String[] args) {
        String[] logs = {"accB", "accA", "accB", "accC"};
        // Sort logs for binary search
        Arrays.sort(logs);

        String target = "accB";

        // Linear search counts
        Counter linearCmpFirst = new Counter();
        Counter linearCmpLast = new Counter();

        int firstIndex = linearFirstOccurrence(logs, target, linearCmpFirst);
        int lastIndex = linearLastOccurrence(logs, target, linearCmpLast);

        printLinearResult(target, firstIndex, linearCmpFirst.getCount(), true);
        printLinearResult(target, lastIndex, linearCmpLast.getCount(), false);

        // Binary search counts
        Counter binaryCmp = new Counter();
        int foundIndex = binarySearch(logs, target, binaryCmp);
        int totalCount = countOccurrences(logs, target, foundIndex);

        printBinaryResult(target, foundIndex, binaryCmp.getCount(), totalCount);
    }
}

// Simple counter class to count comparisons
class Counter {
    private int count = 0;
    public void increment() { count++; }
    public int getCount() { return count; }
}