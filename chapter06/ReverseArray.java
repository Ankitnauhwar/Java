public class ReverseArray {
    public static void main(String[] args){
        int[] arr = {12, 34, 45, 67,78};
        for(int ele : arr){
            System.out.print(ele + " ");
        }
        // Note: Arrays in Java do not have a reverse() method
        // To reverse an array, you would need to implement it manually or use Collections.reverse() with a List
        System.out.print("\n");
        System.out.print("Reversed array: ");
        for(int i = arr.length - 1; i >= 0; i--){
            System.out.print(arr[i] + " ");
        }
    } 
}
