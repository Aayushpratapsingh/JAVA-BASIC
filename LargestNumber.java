public class LargestNumber {
    int[] arr;

    public int getLargest(int[] arr) {
        int n = arr.length;
        int Large = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] > Large) {
                Large = arr[i];
            }
        }
        return Large;
    }
    public static void main(String[] args) {
        int[] array = { 1, 2, 6, 3, 5, 8};
        LargestNumber largestNumber = new LargestNumber();
        largestNumber.arr = array;
        System.out.println("LARGEST NUMBER: "+ largestNumber.getLargest(array));
    }
}
