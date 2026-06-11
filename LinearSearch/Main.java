import java.util.*;

class Main {

    // Linear Search: searches for 'target' in arr[0..i-1]
    // Returns the index if found, -1 otherwise
    static int search(int[] arr, int i, int target) {
        for (int j = 0; j < i; j++) {
            if (arr[j] == target) {
                return j;
            }
        }
        return -1;
    }

    public static void main(String args[]) {
        int arr[] = {1, 2, 3, 4, 5, 7, 10};
        int target = 7;
        int i = arr.length;

        int p = search(arr, i, target);

        if (p != -1) {
            System.out.println("Element " + target + " found at index: " + p);
        } else {
            System.out.println("Element " + target + " not found.");
        }
    }
}
