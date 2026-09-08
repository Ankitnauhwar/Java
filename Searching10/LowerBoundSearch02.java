public class LowerBoundSearch02 {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9, 11, 13, 15};
        int n = arr.length;
        int target = 8;
        int lb = n;
        int low = 0, high = n - 1;

        while (low <= high) {
            int mid =  low + (high - low) / 2;
            if (arr[mid] >= target) {
                lb = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        System.out.println("Lower bound index for target " + target + " is: " + lb);
    }  
    }

