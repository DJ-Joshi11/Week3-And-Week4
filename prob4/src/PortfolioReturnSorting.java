import java.util.*;

class Asset {
    String symbol;
    double returnRate;  // e.g. 0.12 for 12%
    double volatility;

    public Asset(String symbol, double returnRate, double volatility) {
        this.symbol = symbol;
        this.returnRate = returnRate;
        this.volatility = volatility;
    }

    @Override
    public String toString() {
        return symbol + ":" + (returnRate * 100) + "%";
    }
}

public class PortfolioReturnSorting {

    // Merge Sort by returnRate ascending (stable)
    public static void mergeSort(Asset[] arr, int left, int right, Asset[] temp) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSort(arr, left, mid, temp);
        mergeSort(arr, mid + 1, right, temp);
        merge(arr, left, mid, right, temp);
    }

    private static void merge(Asset[] arr, int left, int mid, int right, Asset[] temp) {
        int i = left, j = mid + 1, k = left;
        while (i <= mid && j <= right) {
            // Stable comparison: use <= for returnRate
            if (arr[i].returnRate <= arr[j].returnRate) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }
        while (i <= mid) temp[k++] = arr[i++];
        while (j <= right) temp[k++] = arr[j++];
        for (int idx = left; idx <= right; idx++) {
            arr[idx] = temp[idx];
        }
    }

    // Quick Sort by returnRate DESC, then volatility ASC
    public static void quickSort(Asset[] arr, int low, int high) {
        if (low < high) {
            int p = partition(arr, low, high);
            quickSort(arr, low, p - 1);
            quickSort(arr, p + 1, high);
        }
    }

    private static int partition(Asset[] arr, int low, int high) {
        // Median-of-3 pivot selection
        int mid = low + (high - low) / 2;
        Asset pivot = medianOfThree(arr[low], arr[mid], arr[high]);

        int pivotIndex = findIndex(arr, low, high, pivot);
        swap(arr, pivotIndex, high);

        Asset pivotVal = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            // Compare by returnRate DESC, volatility ASC
            if (compareAssets(arr[j], pivotVal) < 0) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    private static Asset medianOfThree(Asset a, Asset b, Asset c) {
        if (compareAssets(a, b) < 0) {
            if (compareAssets(b, c) < 0) return b;
            else if (compareAssets(a, c) < 0) return c;
            else return a;
        } else {
            if (compareAssets(a, c) < 0) return a;
            else if (compareAssets(b, c) < 0) return c;
            else return b;
        }
    }

    private static int findIndex(Asset[] arr, int low, int high, Asset target) {
        for (int i = low; i <= high; i++) {
            if (arr[i] == target) return i;
        }
        return high; // fallback
    }

    private static void swap(Asset[] arr, int i, int j) {
        Asset temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // Returns negative if a < b (based on composite key),
    // zero if equal,
    // positive if a > b.
    // For quicksort partition: a < b means a should come after b in descending order.
    private static int compareAssets(Asset a, Asset b) {
        // returnRate DESC order (higher first)
        if (a.returnRate > b.returnRate) return -1;
        if (a.returnRate < b.returnRate) return 1;
        // volatility ASC order (lower first)
        return Double.compare(a.volatility, b.volatility);
    }

    public static void main(String[] args) {
        Asset[] portfolio = {
                new Asset("AAPL", 0.12, 0.3),
                new Asset("TSLA", 0.08, 0.5),
                new Asset("GOOG", 0.15, 0.4),
                new Asset("MSFT", 0.12, 0.25),
                new Asset("AMZN", 0.08, 0.6)
        };

        Asset[] temp = new Asset[portfolio.length];

        // Merge Sort ascending by returnRate
        mergeSort(portfolio, 0, portfolio.length - 1, temp);
        System.out.println("Merge Sort ascending by returnRate:");
        System.out.println(Arrays.toString(portfolio));

        // Quick Sort descending by returnRate, then volatility ascending
        quickSort(portfolio, 0, portfolio.length - 1);
        System.out.println("Quick Sort descending by returnRate + volatility ascending:");
        System.out.println(Arrays.toString(portfolio));
    }
}