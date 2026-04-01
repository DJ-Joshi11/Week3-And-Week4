import java.util.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

class Transaction {
    String id;
    double fee;
    LocalTime timestamp;

    public Transaction(String id, double fee, String ts) {
        this.id = id;
        this.fee = fee;
        this.timestamp = LocalTime.parse(ts, DateTimeFormatter.ofPattern("HH:mm"));
    }

    @Override
    public String toString() {
        return id + ":" + fee + "@" + timestamp;
    }
}

public class TransactionFeeAudit {

    // ---------------- BUBBLE SORT (fee ascending, stable) ----------------
    public static void bubbleSortFee(List<Transaction> transactions) {
        int n = transactions.size();
        int passes = 0;
        int swaps = 0;
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            passes++;
            for (int j = 0; j < n - 1 - i; j++) {
                if (transactions.get(j).fee > transactions.get(j + 1).fee) {
                    Collections.swap(transactions, j, j + 1);
                    swapped = true;
                    swaps++;
                }
            }
            if (!swapped) break; // Early termination
        }

        System.out.println("BubbleSort (fee ascending): " + transactions);
        System.out.println("Passes: " + passes + ", Swaps: " + swaps);
    }

    // ---------------- INSERTION SORT (fee + timestamp, stable) ----------------
    public static void insertionSortFeeTimestamp(List<Transaction> transactions) {
        int n = transactions.size();
        int shifts = 0;

        for (int i = 1; i < n; i++) {
            Transaction key = transactions.get(i);
            int j = i - 1;

            while (j >= 0 &&
                    (transactions.get(j).fee > key.fee ||
                            (transactions.get(j).fee == key.fee && transactions.get(j).timestamp.isAfter(key.timestamp)))) {
                transactions.set(j + 1, transactions.get(j));
                j--;
                shifts++;
            }
            transactions.set(j + 1, key);
        }

        System.out.println("InsertionSort (fee+timestamp): " + transactions);
        System.out.println("Shifts: " + shifts);
    }

    // ---------------- FLAG HIGH-FEE OUTLIERS ----------------
    public static void flagHighFeeOutliers(List<Transaction> transactions, double threshold) {
        List<Transaction> outliers = new ArrayList<>();
        for (Transaction t : transactions) {
            if (t.fee > threshold) outliers.add(t);
        }

        if (outliers.isEmpty()) {
            System.out.println("High-fee outliers: none");
        } else {
            System.out.println("High-fee outliers: " + outliers);
        }
    }

    // ---------------- MAIN ----------------
    public static void main(String[] args) {
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction("id1", 10.5, "10:00"));
        transactions.add(new Transaction("id2", 25.0, "09:30"));
        transactions.add(new Transaction("id3", 5.0, "10:15"));
        transactions.add(new Transaction("id4", 55.0, "11:00")); // high-fee outlier

        System.out.println("Original Transactions: " + transactions);

        // Decide sorting method based on batch size
        if (transactions.size() <= 100) {
            bubbleSortFee(new ArrayList<>(transactions)); // small batch -> bubble
        }
        if (transactions.size() <= 1000) {
            insertionSortFeeTimestamp(new ArrayList<>(transactions)); // medium batch -> insertion
        }

        // Flag outliers
        flagHighFeeOutliers(transactions, 50.0);
    }
}