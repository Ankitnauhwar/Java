public class TransformArray5 {
    public static void main(String[] args) {
        int[] arr = {5, 2, 9, 1, 5, 6};
        transformArray(arr);
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }

    public static void transformArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i] * 2;
        }
    }
}
