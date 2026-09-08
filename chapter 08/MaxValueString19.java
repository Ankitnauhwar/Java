public class MaxValueString19 {
    public static void main(String[] args) {
        String str = "hello world";
        char maxChar = str.charAt(0);

        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) > maxChar) {
                maxChar = str.charAt(i);
            }
        }

        System.out.println("The maximum character in the string is: " + maxChar);
    }
}
