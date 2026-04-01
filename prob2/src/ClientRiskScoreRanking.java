import java.util.*;

class Client {
    String name;
    int riskScore;
    double accountBalance;

    public Client(String name, int riskScore, double accountBalance) {
        this.name = name;
        this.riskScore = riskScore;
        this.accountBalance = accountBalance;
    }

    @Override
    public String toString() {
        return name + ":" + riskScore + " (Balance: " + accountBalance + ")";
    }
}

public class ClientRiskScoreRanking {

    // Bubble Sort ascending by riskScore, count swaps
    public static int bubbleSortAsc(Client[] clients) {
        int n = clients.length;
        int swaps = 0;
        for (int i = 0; i < n -1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i -1; j++) {
                if (clients[j].riskScore > clients[j+1].riskScore) {
                    Client temp = clients[j];
                    clients[j] = clients[j+1];
                    clients[j+1] = temp;
                    swaps++;
                    swapped = true;
                }
            }
            if (!swapped) break; // Early termination if no swaps
        }
        return swaps;
    }

    // Insertion Sort descending by riskScore; if tie, then descending accountBalance
    public static void insertionSortDesc(Client[] clients) {
        int n = clients.length;
        for (int i = 1; i < n; i++) {
            Client key = clients[i];
            int j = i - 1;
            while (j >= 0 && (clients[j].riskScore < key.riskScore ||
                    (clients[j].riskScore == key.riskScore && clients[j].accountBalance < key.accountBalance))) {
                clients[j+1] = clients[j];
                j--;
            }
            clients[j+1] = key;
        }
    }

    public static void printTopRisks(Client[] clients, int topCount) {
        System.out.println("Top " + topCount + " risks:");
        for (int i = 0; i < Math.min(topCount, clients.length); i++) {
            System.out.println(clients[i]);
        }
    }

    public static void main(String[] args) {
        Client[] clients = {
                new Client("clientC", 80, 10000.0),
                new Client("clientA", 20, 5000.0),
                new Client("clientB", 50, 7500.0),
                new Client("clientD", 80, 12000.0),
                new Client("clientE", 35, 4000.0)
        };

        // Bubble sort ascending by riskScore
        Client[] bubbleSorted = clients.clone();
        int swaps = bubbleSortAsc(bubbleSorted);
        System.out.println("Bubble Sort (riskScore ascending): " + Arrays.toString(bubbleSorted));
        System.out.println("Swaps: " + swaps);

        // Insertion sort descending by riskScore then accountBalance
        Client[] insertionSorted = clients.clone();
        insertionSortDesc(insertionSorted);
        System.out.println("\nInsertion Sort (riskScore DESC, accountBalance DESC): " + Arrays.toString(insertionSorted));

        // Print top 10 highest risk clients (or all if fewer)
        printTopRisks(insertionSorted, 10);
    }
}