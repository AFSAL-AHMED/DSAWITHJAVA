import java.util.*;

class Main {

    // Inserts 'key' at position 'pos' in array 'arr' of current size 'n'
    // Returns the new size of the array
    static int insertelement(int[] arr, int n, int key, int pos) {
        // Shift elements to the right to make room for the new element
        for (int i = n - 1; i >= pos; i--) {
            arr[i + 1] = arr[i];
        }
        arr[pos] = key;
        return n + 1;
    }

    public static void main(String args[]) {
        int i;
        int[] arr = new int[20];

        // Initial array elements
        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;

        int n = 3;    // Current number of elements
        int key = 40; // Element to insert
        int pos = 3;  // Position to insert at (0-indexed)

        System.out.println("Before Insertion:");
        for (i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }

        n = insertelement(arr, n, key, pos);

        System.out.println("After Insertion:");
        for (i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
    }
}
