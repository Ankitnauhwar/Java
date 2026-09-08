public class SortZeroesOnes09 {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 1, 0, 1, 0, 1};
        // First method:
        // int countZeroes = 0;
        // int countOnes = 0;

        // // Count the number of zeroes and ones
        // for (int i = 0; i < arr.length; i++) {
        //     if (arr[i] == 0) {
        //         countZeroes++;
        //     } else {
        //         countOnes++;
        //     }
        // }

        // // Fill the array with zeroes followed by ones
        // for (int i = 0; i < countZeroes; i++) {
        //     arr[i] = 0;
        // }
        // for (int i = countZeroes; i < arr.length; i++) {
        //     arr[i] = 1;
        // }

        // // Print the sorted array
        // System.out.print("Sorted array: ");
        // for (int i = 0; i < arr.length; i++) {
        //     System.out.print(arr[i] + " ");
        // }
    // Second method:
        int n = arr.length;
        int i = 0 , j = n-1;
        while(i < j){

            if (arr[i] == 0) i++;
            if (arr[j] == 1) j--;
            if (arr[i] == 1 && arr[j] == 0) {
               arr[i] = 0;
               arr[j] = 1; 
               i++;
               j--;
    
        }
       
        }
        for(int element : arr){
            System.out.print(element + " ");
        }
        System.out.println();

    }
}

        