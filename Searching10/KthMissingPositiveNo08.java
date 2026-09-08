public class KthMissingPositiveNo08 {
    public static void main(String[] args) {
        int[] arr = {2, 3, 4, 7, 11};
        int k = 3;
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] - mid - 1 < k) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        System.out.println("The " + k + "th missing positive number is: " + (low + k));
    }
}
