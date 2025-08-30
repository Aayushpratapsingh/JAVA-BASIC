public class Recursion {
    static void sort(int[] a, int start, int mid, int end) {
        int i = start;
        int j = mid;
        int[] temp = new int[end - start];
        int k = 0;

        while (i < mid && j < end) {
            if (a[i] < a[j]) {
                temp[k++] = a[i++];
            } else {
                temp[k++] = a[j++];
            }
        }
        while (j < end) {
            temp[k++] = a[j++];
        }

        while (i < mid) {
            temp[k++] = a[i++];
        }
       
        k = 0;
        for (i = start; i < end; i++) {
            a[i++] = temp[k++];
        }
    }

    public static void main(String[] args) {
        int[] a = { 5, 2, 8, 1, 9, 10, 12, 3 };
        int size = a.length;

        System.out.println("Array before sorting:");
        for (int i = 0; i < size; i++) {
            System.out.print(a[i] + " ");
        }

        // Call the sort function inside main()
        sort(a, 0, 2, 4);
    
        System.out.println("\nArray after sorting:");
        for (int i = 0; i < size; i++) {
            System.out.print(a[i] + " ");
        }
    }
}

