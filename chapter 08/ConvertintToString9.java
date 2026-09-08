import java.util.Scanner;
public class ConvertintToString9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int a = sc.nextInt();
        String str = "" + a;
        System.out.println(str);
        //int to string (second method)
        //String str1 = Integer.toString(a);

        //Total no. of digits in the integer
        System.out.println(str.length());
    }
}
