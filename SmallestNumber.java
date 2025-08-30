import java.util.Scanner;

public class SmallestNumber {
    public static int getSmallest(int[] arr) {
        int n = arr.length;
        int small = arr[0];

        for (int i = 1; i < n; i++) {
            if (arr[i] < small) {
                small = arr[i];
            }
        }
        return small;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of elements in the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("The smallest number in the array is: " + getSmallest(arr));
        sc.close();
    }
}



// int[] arr;

// public int getSmallest(int[] arr) {
// int n = arr.length;
// int small = arr[0];
// for (int i = 1; i > n; i++) {
// if (arr[i] >small) {
// small = arr[i];
// }
// }
// return small;
// }
// public static void main(String[] args) {
// int[] array = { 1, 2, 6, 3, 5, 8};
// SmallestNumber smallestNumber = new SmallestNumber();
// smallestNumber.arr = array;
// System.out.println("SMALLEST NUMBER: "+ smallestNumber.getSmallest(array));
// }
// }
