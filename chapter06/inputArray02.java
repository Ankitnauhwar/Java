import java.util.Scanner;
public class inputArray02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
        for(int i=0; i<5; i++){
            System.out.println("Enter the value of arr["+i+"]");
            arr[i] = sc.nextInt();
        }
        for(int i=0; i<5; i++){
            System.out.println(arr[i]);
        }
}
}