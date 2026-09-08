public class Interning10 {
    public static void main(String[] args) {
        String str1 = "Aman";
        //interning
        String str2 = "Aman";
        //New keyword
        String str3 = new String("Aman");
        System.out.println(str1 == str2);
        System.out.println(str1 == str3);
    }
}
