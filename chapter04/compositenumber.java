import java.util.Scanner;

public class compositenumber {
    public static void main(String[] args) {    
     Scanner sc = new Scanner(System.in);
        System.out.print("Enter number:");
        int n = sc.nextInt();
        int X = 0; //X is prime number
        for(int i = 2; i <=n-1; i++){
            if(n % i == 0){
                System.out.println("The number is composite");
                X = 1; //X is composite number
                break;
            }
           
        }
        if(n == 1) System.out.println("neither prime nor composite");
        else if(X == 0) System.out.println("The number is prime"); 
}


}