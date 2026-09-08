import java.util.Scanner;

public class oddnumberTriangle {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        // 1st method
        // for (int i = 1; i <= n; i++) {
        //     for (int j = 1; j <= i; j++) {
        //         System.out.print(2*j-1+" ");
        //     }
        //2nd method
        for (int i = 1; i <= n; i++) {
        int a = 1;

            for (int j = 1; j <= i; j++) {
                System.out.print(a+" ");   
                a += 2;
            }
            System.out.println();
        }
    }
}
