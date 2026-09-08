public class FirstAndLastPosition05 {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5,5,5,7, 9, 11, 13, 15};
        int n = arr.length;
        int target = 5;
        int first = -1, last = -1;
        int low = 0, high = n - 1;

        // Find first occurrence
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) {
                first = mid;
                high = mid - 1; // Continue searching in the left half
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        // Reset low and high for finding last occurrence
        low = 0;
        high = n - 1;

        // Find last occurrence
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) {
                last = mid;
                low = mid + 1; // Continue searching in the right half
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("First occurrence of " + target + " is at index: " + first);
        System.out.println("Last occurrence of " + target + " is at index: " + last);
    }
}
