import java.util.*;

class Main {

    // Inserts 'key' at position 'pos' in array 'arr' of current size 'n'
    // Returns the new size of the array
    static int insertelement(int[] arr, int n, int key, int pos) {
        for (int i = n - 1; i >= pos; i--) {
            arr[i + 1] = arr[i];
        }
        arr[pos] = key;
        return n + 1;
    }

    // Finds 'key' in arr[0..n-1]
    // Returns its index if found, -1 otherwise
    static int findelement(int[] arr, int key, int n) {
        for (int i = 0; i < n; i++) {
            if (arr[i] == key) {
                return i;
            }
        }
        return -1;
    }

    // Deletes 'key' from arr[0..n-1] by shifting elements left
    // Returns the new size of the array
    static int deletelement(int[] arr, int n, int key) {
        int posi = findelement(arr, key, n);
        if (posi == -1) {
            System.out.println("Element not found");
            return n; // size unchanged
        }
        // Shift elements left to overwrite the deleted element
        for (int i = posi; i < n - 1; i++) {
            arr[i] = arr[i + 1];
        }
        return n - 1;
    }

    public static void main(String args[]) {
        int i;
        int[] arr = new int[20];
        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;
        int n = 3;
        int key = 10;

        System.out.println("Before Deletion:");
        for (i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }

        n = deletelement(arr, n, key);

        System.out.println("After Deletion:");
        for (i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
    }
}
