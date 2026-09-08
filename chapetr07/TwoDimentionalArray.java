import java.util.Scanner;
public class TwoDimentionalArray {
    public static void main(String[] args) {
        int[][] arr = new int[2][3];
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the elements of the 2D array: ");

        // Input elements into the 2D array
        for(int i = 0; i<2; i++){
            for(int j = 0; j<3; j++){
                arr[i][j] = sc.nextInt();
                
            }
           
        }
        // Print the elements of the 2D array
        for(int i = 0; i<2; i++){
            for(int j = 0; j<3; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

    }



}
