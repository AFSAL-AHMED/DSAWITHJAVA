import java.util.*;

class Main {

    // Binary Search: searches for 'target' in sorted arr[low..high]
    // Returns the index if found, -1 otherwise
    static int binarysearch(int arr[], int high, int low, int target) {
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) {
                return mid;
            }
            if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String args[]) {
        int arr[] = {1, 2, 3, 4, 5, 6, 7, 8, 10};
        int n = arr.length;
        int low = 0;
        int high = n - 1;
        int target = 7;

        int p = binarysearch(arr, high, low, target);

        if (p != -1) {
            System.out.println("Element " + target + " found at index: " + p);
        } else {
            System.out.println("Element " + target + " not found.");
        }
    }
}
