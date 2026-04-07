import java.util.*;

public class Question5 {

    // Counter for comparisons
    static int linearComparisons = 0;
    static int binaryComparisons = 0;

    // ---------------- LINEAR SEARCH ----------------
    // Find first occurrence
    public static int linearFirst(String[] arr, String target) {
        linearComparisons = 0;
        for (int i = 0; i < arr.length; i++) {
            linearComparisons++;
            if (arr[i].equals(target)) {
                return i;
            }
        }
        return -1;
    }

    // Find last occurrence
    public static int linearLast(String[] arr, String target) {
        int lastIndex = -1;
        for (int i = 0; i < arr.length; i++) {
            linearComparisons++;
            if (arr[i].equals(target)) {
                lastIndex = i;
            }
        }
        return lastIndex;
    }

    // ---------------- BINARY SEARCH ----------------
    // Find first occurrence (leftmost)
    public static int binaryFirst(String[] arr, String target) {
        int low = 0, high = arr.length - 1;
        int result = -1;
        binaryComparisons = 0;

        while (low <= high) {
            int mid = (low + high) / 2;
            binaryComparisons++;

            int cmp = arr[mid].compareTo(target);

            if (cmp == 0) {
                result = mid;
                high = mid - 1; // move left
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return result;
    }

    // Find last occurrence (rightmost)
    public static int binaryLast(String[] arr, String target) {
        int low = 0, high = arr.length - 1;
        int result = -1;

        while (low <= high) {
            int mid = (low + high) / 2;
            binaryComparisons++;

            int cmp = arr[mid].compareTo(target);

            if (cmp == 0) {
                result = mid;
                low = mid + 1; // move right
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return result;
    }

    // Count occurrences using binary search
    public static int countOccurrences(String[] arr, String target) {
        int first = binaryFirst(arr, target);
        if (first == -1) return 0;

        int last = binaryLast(arr, target);
        return last - first + 1;
    }

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {

        String[] logs = {"accB", "accA", "accB", "accC"};

        // -------- LINEAR SEARCH --------
        int firstLinear = linearFirst(logs, "accB");
        int lastLinear = linearLast(logs, "accB");

        System.out.println("Linear Search:");
        System.out.println("First occurrence of accB: " + firstLinear);
        System.out.println("Last occurrence of accB: " + lastLinear);
        System.out.println("Comparisons: " + linearComparisons);

        // -------- SORT FOR BINARY --------
        Arrays.sort(logs);

        System.out.println("\nSorted Logs: " + Arrays.toString(logs));

        // -------- BINARY SEARCH --------
        int firstBinary = binaryFirst(logs, "accB");
        int lastBinary = binaryLast(logs, "accB");
        int count = countOccurrences(logs, "accB");

        System.out.println("\nBinary Search:");
        System.out.println("First occurrence of accB: " + firstBinary);
        System.out.println("Last occurrence of accB: " + lastBinary);
        System.out.println("Count: " + count);
        System.out.println("Comparisons: " + binaryComparisons);
    }
}
