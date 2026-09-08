public class InsertAndDeleteStringbuilder13 {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("suresh  raina");
        sb.insert(7, "kumar");
        System.out.println(sb);
        sb.delete(7, 12);
        System.out.println(sb);

        // reverse the string
        sb.reverse();
        System.out.println(sb);
    }
}
