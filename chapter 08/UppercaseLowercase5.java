public class UppercaseLowercase5 {
    public static void main(String[] args) {
        String name = "Ankit nauhwar , 234, @#$% ";
        String upperCaseName = name.toUpperCase();
        String lowerCaseName = name.toLowerCase();
        System.out.println("Original Name: " + name);
        System.out.println("Uppercase Name: " + upperCaseName);
        System.out.println("Lowercase Name: " + lowerCaseName);

        //concatenate two strings
        String a = "Ankit";
        String b = "Nauhwar";
        String fullName = a + " " + b;
        System.out.println("Full Name: " + fullName);

    }
}
