import java.util.Scanner;

public class LargestOddInteger {
    public static int getLargestNumber(int[] arr) {
        int n = arr.length;
        int large = 0;

        // largest odd number find garne-------------------

        for (int i = 0; i < n; i++) {
            if (large < arr[i] && arr[i] % 2 != 0) {
                large = arr[i];
            }
        }
        return large;
    }

    public static void main(String[] args) {

        // user bata array magako------------------
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter a number of array: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        System.out.println("enter the array elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();

        }
        
        System.out.println("largest odd number amoung array: " + getLargestNumber(arr));

        scanner.close();

    }

}
