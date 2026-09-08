public class SortingString14 {
    public static void main(String[] args) {
        String str = "Amit yadav";
        char[] charArray = str.toCharArray();
        java.util.Arrays.sort(charArray);
        String sortedStr = new String(charArray);
        System.out.println(sortedStr);
    }
}
