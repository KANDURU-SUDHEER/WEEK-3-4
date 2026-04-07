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
        return name + ":" + riskScore;
    }
}

public class Question2 {

    // -------- Bubble Sort (Ascending by Risk Score) --------
    public static void bubbleSortAscending(Client[] arr) {
        int n = arr.length;
        int swaps = 0;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].riskScore > arr[j + 1].riskScore) {
                    // swap
                    Client temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swaps++;
                    swapped = true;

                    // Visualization of swap
                    System.out.println("Swap: " + Arrays.toString(arr));
                }
            }

            if (!swapped) break; // Early termination
        }

        System.out.println("Bubble Sorted (Ascending): " + Arrays.toString(arr));
        System.out.println("Total Swaps: " + swaps);
    }

    // -------- Insertion Sort (Descending by Risk Score, then Account Balance) --------
    public static void insertionSortDescending(Client[] arr) {
        int n = arr.length;

        for (int i = 1; i < n; i++) {
            Client key = arr[i];
            int j = i - 1;

            // Descending by riskScore, then by accountBalance
            while (j >= 0 && compare(arr[j], key) < 0) {
                arr[j + 1] = arr[j]; // shift right
                j--;
            }

            arr[j + 1] = key;
        }

        System.out.println("Insertion Sorted (Descending): " + Arrays.toString(arr));
    }

    // Comparator for descending order
    private static int compare(Client c1, Client c2) {
        if (c1.riskScore != c2.riskScore) {
            return Integer.compare(c1.riskScore, c2.riskScore);
        }
        return Double.compare(c1.accountBalance, c2.accountBalance);
    }

    // -------- Top N Highest Risk Clients --------
    public static void printTopN(Client[] arr, int n) {
        System.out.print("Top " + n + " highest risk clients: ");

        for (int i = 0; i < Math.min(n, arr.length); i++) {
            System.out.print(arr[i].name + "(" + arr[i].riskScore + ") ");
        }
        System.out.println();
    }

    // -------- Main Method --------
    public static void main(String[] args) {

        Client[] clients = {
                new Client("clientC", 80, 5000),
                new Client("clientA", 20, 2000),
                new Client("clientB", 50, 3000)
        };

        // Clone arrays for separate operations
        Client[] bubbleArr = clients.clone();
        Client[] insertionArr = clients.clone();

        // Bubble Sort (Ascending)
        bubbleSortAscending(bubbleArr);

        // Insertion Sort (Descending)
        insertionSortDescending(insertionArr);

        // Top 3 (or Top 10 in real scenario)
        printTopN(insertionArr, 3);
    }
}
