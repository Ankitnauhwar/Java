import java.util.Scanner;

public class Apseries {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.print("Enter the number of terms in the AP series: ");   
        int n = sc.nextInt();
        // AP series: 1,3,5,7,9,...
        //1st method
        for(int i = 1; i <=2*n-1; i += 2) { 
          System.out.println(i);
        }

        //2nd method
        //int a =1;
        //for (int i = 1; i <= n; i++) {
            //System.out.println(a);
            //a += 2;
        
    }
}
