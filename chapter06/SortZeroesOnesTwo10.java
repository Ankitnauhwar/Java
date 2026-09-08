public class SortZeroesOnesTwo10 {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 2, 1, 0, 1, 2, 0, 1};
        int countZeroes = 0;
        int countOnes = 0;
        // Count the number of zeroes, ones, and twos
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                countZeroes++;
            } else if (arr[i] == 1) {
                countOnes++;
            }
        }
        // Fill the array with zeroes, then ones, then twos
        for(int i = 0; i < arr.length; i++) {
            if (i < countZeroes) {
                arr[i] = 0;
            } else if (i < countZeroes + countOnes) {
                arr[i] = 1;
            } else {
                arr[i] = 2;
            }
        }
        // Print the sorted array
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
