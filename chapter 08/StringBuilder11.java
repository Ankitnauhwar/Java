import java.util.Scanner;
public class StringBuilder11 {
    public static void main(String[] args) {
        //Input String builder
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String s = sc.nextLine();
        StringBuilder sb = new StringBuilder(s);
        for (int i = 0; i < sb.length(); i++) {
            if (i % 2 == 0) sb.setCharAt(i, 'a');
        }
        System.out.println(sb);
        sb.setCharAt(0, 'A');
        System.out.println(sb);
    }
}
