public class InsertionSort {
    public static void main(String[] args) {
        // Sample array to be sorted
        int[] arr = {5, 2, 4, 1, 3};

        // Call the insertion sort method
        insertionSort(arr);

        // Print the sorted array
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }

    // Simple insertion sort method
    public static void insertionSort(int[] arr) {
        // Loop from the second element to the end of the array
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];  // The element to be inserted in the sorted part
            int j = i - 1;

            // Shift elements of the sorted part that are greater than key to one position ahead
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            // Insert key at its correct position
            arr[j + 1] = key;
        }
    }
}