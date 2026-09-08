public class togglechars {
    public static void main(String[] args) {
        String s = "Aman kumar";
        String str = "";
        for (int i = 0; i < s.length(); i++) {
            if (i % 2 == 0) str += Character.toUpperCase(s.charAt(i));  
            else str += Character.toLowerCase(s.charAt(i));
                
            }
            s = str;
            System.out.println(s);
        }
}
