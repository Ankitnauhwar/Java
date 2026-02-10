import java.util.Scanner;
public class input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        double n = sc.nextDouble();
        double square = n * n;

        System.out.println("You entered: " + n + " and its square is: " + square);
        sc.close();
    }
}
