public class RotateMatrixby90DegreeClockwise5 {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int[][] rotated = new int[3][3];
        for(int i = 0; i<arr.length; i++){
            for(int j = 0; j<arr[i].length; j++){
                rotated[j][arr.length - 1 - i] = arr[i][j];
            }
        }
        System.out.println("The matrix rotated by 90 degrees clockwise is: ");
        for(int i = 0; i<rotated.length; i++){
            for(int j = 0; j<rotated[i].length; j++){
                System.out.print(rotated[i][j] + " ");
            }
            System.out.println();
        }
    }                  
}
