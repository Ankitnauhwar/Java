public class NextGreatestElement12 {
    public static void main(String[] args) {
        int[] arr = {4, 5, 2, 10, 8 ,23 , 45,4};
        int n = arr.length;
        int[] nextGreater = new int[n];
        nextGreater[n-1] = -1; // Default to -1 if no greater element is found
        for (int i = 0; i < n; i++) {
            int mx = Integer.MIN_VALUE;
            for (int j = i + 1; j < n; j++) {
                mx = Math.max(mx, arr[j]);
    
                }
                nextGreater[i] = mx;
            }
        
            System.out.print("Original array: ");
        for (int element : arr) {
            System.out.print(element + " ");
        }
        System.out.println();
        System.out.print("Next greatest elements: ");
        for (int element : nextGreater) {
            System.out.print(element + " ");
        }
        System.out.println();

    }
}

