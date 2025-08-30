public class ArrayisSortorSort{
    public static boolean isSorted(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
                }
                }
                return true;

    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int[] arr2 = {4, 5, 2, 1, 3};
        System.out.println( "arr: "+ isSorted(arr));
        System.out.println("arr2: "+isSorted(arr2));
 
    }
}