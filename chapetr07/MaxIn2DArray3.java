public class MaxIn2DArray3 {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3},
            {4, 15, 6},
            {7, 8, 9}
        };
        int max = arr[0][0];
        int sum = 0;
        for(int i = 0; i<arr.length; i++){
            for(int j = 0; j<arr[i].length; j++){
                if(arr[i][j] > max){
                    max = arr[i][j];
                    
                }
                sum += arr[i][j];
            }
        }
        System.out.println("The maximum element in the 2D array is: " + max);
        System.out.println("The sum of the maximum elements in the 2D array is: " + sum);
    }
}
