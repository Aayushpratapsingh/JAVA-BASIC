public class SecondLargest {
        public static int secondLargestNumber(int[] arr) {
            int n = arr.length;
            int large = 0;
            int secondLarge = 0;
            for (int i = 0; i < n; i++) 
                 if(arr[i] > large ){
                    large = arr[i];
                 }
                 for (int i = 0; i < n; i++) {
                    if(arr[i] > secondLarge && arr[i] != large){
                        secondLarge = arr[i];
            }
        }
                        return secondLarge;
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int secondLargest = secondLargestNumber(arr);
        System.out.println("Second Largest Number: " + secondLargest);
    }
}
    