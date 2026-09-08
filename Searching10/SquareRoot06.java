public class SquareRoot06 {
    public static void main(String[] args) {
        int n = 15;
        int low = 0, high = n;
    // Square root of a number can be found using binary search. The square root of a number n lies between 0 and n.
    //   Square root of a sorted array.
    while (low <= high) {
            int mid = low + (high - low) / 2;
            if (mid * mid == n) {
             //use mid == n / mid to avoid overflow(any big number)
             // ya uses (long)x   
                System.out.println("Square root of " + n + " is: " + mid);
                return;
            } else if (mid * mid < n) { 
                //use mid < n / mid to avoid overflow(any big number) 
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        System.out.println("Square root of " + n + " is: " + high);
    }
}
