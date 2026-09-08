public class Substring6 {
    public static void main(String[] args) {
        String str = "Amazing java programming Language";
        String subStr1 = str.substring(0,8);
        String subStr2 = str.substring(8, 13);
        String subStr3 = str.substring(13, 24);
        System.out.println("Original String:" + str);
        System.out.println("Substring 1: " + subStr1);
        System.out.println("Substring 2: " + subStr2);
        System.out.println("Substring 3: " + subStr3);
    }
}
