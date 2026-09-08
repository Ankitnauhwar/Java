import java.util.Scanner;
public class Gpseries {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter t5he number of term in the GP serries:");
        int n = sc.nextInt();
        //GP series : 1,2,4,8,16,...
        int  a = 1;
        for(int i = 1; i <= n; i++){
            System.out.println(a + " ");
            a = a * 2;
        
        }
    }
}
