public class Largest2ndArray {
    public static void main(String[] args) {
        int[] arr = {5, 2, 9, -1, 5, 6};
        int max = arr[0];
        int secondMax = Integer.MIN_VALUE;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                secondMax = max;
                max = arr[i];
            } else if (arr[i] > secondMax && arr[i] != max) {
                secondMax = arr[i];
            }
        }
        System.out.println("The second largest element in the array is: " + secondMax);
    }
}