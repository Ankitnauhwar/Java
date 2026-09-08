
import java.util.Arrays;

public class BuiltInMethodArray {
    public static void main(String[] args) {
        int[] arr = {5, 2, 9, -1, 5, 6};
        // Using built-in method to sort the array
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        Arrays.sort(arr);
        System.out.println();
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        
    }
}
