import java.util.*;

public class Question6 {

    static int linearComparisons = 0;
    static int binaryComparisons = 0;

    // ---------------- LINEAR SEARCH ----------------
    public static int linearSearch(int[] arr, int target) {
        linearComparisons = 0;
        for (int i = 0; i < arr.length; i++) {
            linearComparisons++;
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    // ---------------- BINARY SEARCH ----------------
    // Find floor (largest <= target)
    public static int findFloor(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int floor = -1;
        binaryComparisons = 0;

        while (low <= high) {
            int mid = (low + high) / 2;
            binaryComparisons++;

            if (arr[mid] == target) {
                return arr[mid];
            } else if (arr[mid] < target) {
                floor = arr[mid]; // possible answer
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return floor;
    }

    // Find ceiling (smallest >= target)
    public static int findCeiling(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int ceiling = -1;

        while (low <= high) {
            int mid = (low + high) / 2;
            binaryComparisons++;

            if (arr[mid] == target) {
                return arr[mid];
            } else if (arr[mid] > target) {
                ceiling = arr[mid]; // possible answer
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ceiling;
    }

    // Find insertion point (lower_bound)
    public static int lowerBound(int[] arr, int target) {
        int low = 0, high = arr.length;

        while (low < high) {
            int mid = (low + high) / 2;

            if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {

        int[] risks = {10, 25, 50, 100};
        int target = 30;

        // -------- LINEAR SEARCH --------
        int linearResult = linearSearch(risks, target);

        System.out.println("Linear Search:");
        if (linearResult == -1) {
            System.out.println("Threshold not found");
        } else {
            System.out.println("Found at index: " + linearResult);
        }
        System.out.println("Comparisons: " + linearComparisons);

        // -------- BINARY SEARCH --------
        int floor = findFloor(risks, target);
        int ceiling = findCeiling(risks, target);
        int insertionPoint = lowerBound(risks, target);

        System.out.println("\nBinary Search:");
        System.out.println("Floor (" + target + "): " + floor);
        System.out.println("Ceiling (" + target + "): " + ceiling);
        System.out.println("Insertion Point (lower_bound): " + insertionPoint);
        System.out.println("Comparisons: " + binaryComparisons);
    }
}