public class PassingArraytoMethod {
    public static void main(String[] args) {
        //call by value
    //     int x = 7;
    //     System.out.print("Value of x before method call: " + x);
    //     change(x);
    //     System.out.println("\nValue of x after method call: " + x);
    // }   
    // public static void change(int a) {
    //     a = 10;
    //     System.out.print("\nValue of a inside method: " + a);
// call by reference
        int [] arr = {5, 2, 9, -1, 5, 6};
        System.out.print("Value of array before method call: " + arr[0]);
        changeArray(arr);
        System.out.println("\nValue of array after method call: " + arr[0]);
    }   
    public static void changeArray(int[] arr) {
        arr[0] = 10;
        System.out.print("\nValue of array inside method: " + arr[0]);
    }                        
}
