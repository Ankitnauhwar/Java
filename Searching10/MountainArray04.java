public class MountainArray04 {
    public static void main(String[] args) {
       int[] arr = {1, 3, 5, 7, 9, 11, 13, 8, 6, 4, 2};
       int n = arr.length;
       int low = 1 , high = n - 2;
       while(low <= high){
           int mid = (low + high) / 2;
           if(arr[mid] > arr[mid - 1] && arr[mid] > arr[mid + 1]){
            System.out.println("Peak element is: " + arr[mid]);
            return ;
           }
            else if(arr[mid] < arr[mid - 1]){
               high = mid - 1;
           } else {
               low = mid + 1;
           }
       }

    }
}
