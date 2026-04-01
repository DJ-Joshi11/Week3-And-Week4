import java.util.*;

class Trade {
    String id;
    int volume;

    public Trade(String id, int volume) {
        this.id = id;
        this.volume = volume;
    }

    @Override
    public String toString() {
        return id + ":" + volume;
    }
}

public class TradeVolumeAnalysis {

    // Merge Sort ascending by volume (stable)
    public static void mergeSort(Trade[] arr, int left, int right, Trade[] temp) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSort(arr, left, mid, temp);
        mergeSort(arr, mid + 1, right, temp);
        merge(arr, left, mid, right, temp);
    }

    private static void merge(Trade[] arr, int left, int mid, int right, Trade[] temp) {
        int i = left, j = mid + 1, k = left;
        while (i <= mid && j <= right) {
            if (arr[i].volume <= arr[j].volume) {  // stable: <= ensures order preserved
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

    // Quick Sort descending by volume (in-place)
    public static void quickSort(Trade[] arr, int low, int high) {
        if (low < high) {
            int p = lomutoPartition(arr, low, high);
            quickSort(arr, low, p - 1);
            quickSort(arr, p + 1, high);
        }
    }

    private static int lomutoPartition(Trade[] arr, int low, int high) {
        // Use median-of-three for pivot index (low, mid, high)
        int mid = low + (high - low) / 2;
        Trade pivot = medianOfThree(arr, low, mid, high);

        // Swap pivot to end
        int pivotIndex = findIndex(arr, low, high, pivot);
        swap(arr, pivotIndex, high);

        int pivotVal = arr[high].volume;
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j].volume >= pivotVal) {  // Descending order
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    private static Trade medianOfThree(Trade[] arr, int low, int mid, int high) {
        Trade a = arr[low], b = arr[mid], c = arr[high];
        if ((a.volume > b.volume) == (a.volume < c.volume)) return a;
        else if ((b.volume > a.volume) == (b.volume < c.volume)) return b;
        else return c;
    }

    private static int findIndex(Trade[] arr, int low, int high, Trade target) {
        for (int i = low; i <= high; i++) {
            if (arr[i] == target) return i;
        }
        return high;  // fallback
    }

    private static void swap(Trade[] arr, int i, int j) {
        Trade temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // Merge two ascending sorted Trade arrays into one ascending array
    public static Trade[] mergeTwoSortedTrades(Trade[] arr1, Trade[] arr2) {
        int n1 = arr1.length, n2 = arr2.length;
        Trade[] merged = new Trade[n1 + n2];
        int i = 0, j = 0, k = 0;

        while (i < n1 && j < n2) {
            if (arr1[i].volume <= arr2[j].volume) {
                merged[k++] = arr1[i++];
            } else {
                merged[k++] = arr2[j++];
            }
        }
        while (i < n1) merged[k++] = arr1[i++];
        while (j < n2) merged[k++] = arr2[j++];
        return merged;
    }

    // Compute total volume of trades
    public static long totalVolume(Trade[] trades) {
        long sum = 0;
        for (Trade t : trades) {
            sum += t.volume;
        }
        return sum;
    }

    public static void main(String[] args) {
        Trade[] morningTrades = {
                new Trade("trade3", 500),
                new Trade("trade1", 100),
                new Trade("trade2", 300)
        };

        Trade[] afternoonTrades = {
                new Trade("trade6", 600),
                new Trade("trade4", 200),
                new Trade("trade5", 400)
        };

        // Merge Sort morning trades (ascending)
        Trade[] temp = new Trade[morningTrades.length];
        mergeSort(morningTrades, 0, morningTrades.length - 1, temp);
        System.out.println("MergeSort morning trades: " + Arrays.toString(morningTrades));

        // Quick Sort afternoon trades (descending)
        quickSort(afternoonTrades, 0, afternoonTrades.length - 1);
        System.out.println("QuickSort afternoon trades (desc): " + Arrays.toString(afternoonTrades));

        // Merge morning + afternoon (both ascending) - so first sort afternoon ascending for merge
        // Re-sort afternoon ascending using mergeSort to prepare for merge
        Trade[] tempAfternoon = new Trade[afternoonTrades.length];
        mergeSort(afternoonTrades, 0, afternoonTrades.length - 1, tempAfternoon);

        // Merge the two sorted lists
        Trade[] merged = mergeTwoSortedTrades(morningTrades, afternoonTrades);
        System.out.println("Merged trades (morning+afternoon): " + Arrays.toString(merged));

        // Calculate total volume
        long total = totalVolume(merged);
        System.out.println("Total volume post-merge: " + total);
    }
}