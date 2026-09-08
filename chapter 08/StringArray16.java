public class StringArray16 {
    public static void main(String[] args) {
        String[] strArray = {"apple", "banana", "cherry", "date"};
        System.out.println("Original array: ");
        for (String str : strArray) {
            System.out.println(str);
        }

        // Sort the array
        java.util.Arrays.sort(strArray);
        System.out.println("\nSorted array: ");
        for (String str : strArray) {
            System.out.println(str);
        }
    }
}
