import java.util.Scanner;
public class InputString7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string:");
        String input = sc.nextLine();
        System.out.println("You entered: " + input);
        sc.close();
        for (int i = 0; i<=input.length(); i++){
            for (int j = i+1; j<=input.length(); j++){
                System.out.println(input.substring(i,j));
            }
            System.out.println();
           
        }


}
}