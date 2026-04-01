import java.util.*;

public class RiskThresholdLookup {

    // Linear search: find exact match, return index or -1, count comparisons
    public static int linearSearch(int[] risks, int target, Counter cmp) {
        for (int i = 0; i < risks.length; i++) {
            cmp.increment();
            if (risks[i] == target) return i;
        }
        return -1;
    }

    // Binary search for floor (largest <= target) and ceiling (smallest >= target)
    public static int binaryFloor(int[] sortedRisks, int target, Counter cmp) {
        int low = 0, high = sortedRisks.length - 1;
        int floor = -1;
        while (low <= high) {
            cmp.increment();
            int mid = low + (high - low) / 2;
            if (sortedRisks[mid] == target) {
                return sortedRisks[mid]; // exact match
            } else if (sortedRisks[mid] < target) {
                floor = sortedRisks[mid];
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return floor;
    }

    public static int binaryCeiling(int[] sortedRisks, int target, Counter cmp) {
        int low = 0, high = sortedRisks.length - 1;
        int ceiling = -1;
        while (low <= high) {
            cmp.increment();
            int mid = low + (high - low) / 2;
            if (sortedRisks[mid] == target) {
                return sortedRisks[mid]; // exact match
            } else if (sortedRisks[mid] > target) {
                ceiling = sortedRisks[mid];
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ceiling;
    }

    public static void main(String[] args) {
        int[] unsortedRisks = {50, 10, 100, 25};
        int[] sortedRisks = {10, 25, 50, 100};
        int threshold = 30;

        // Linear search
        Counter linearCmp = new Counter();
        int linearIndex = linearSearch(unsortedRisks, threshold, linearCmp);
        if (linearIndex != -1)
            System.out.printf("Linear: threshold=%d found at index %d (%d comps)%n",
                    threshold, linearIndex, linearCmp.getCount());
        else
            System.out.printf("Linear: threshold=%d not found (%d comps)%n",
                    threshold, linearCmp.getCount());

        // Binary search for floor and ceiling
        Counter binaryCmp = new Counter();
        int floor = binaryFloor(sortedRisks, threshold, binaryCmp);
        int ceiling = binaryCeiling(sortedRisks, threshold, binaryCmp);
        System.out.printf("Binary floor(%d): %s, ceiling: %s (%d comps)%n",
                threshold,
                (floor != -1 ? floor : "none"),
                (ceiling != -1 ? ceiling : "none"),
                binaryCmp.getCount());
    }
}

// Counter class to track comparisons
class Counter {
    private int count = 0;
    public void increment() { count++; }
    public int getCount() { return count; }
}