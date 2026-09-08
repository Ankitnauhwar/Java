import java.util.ArrayList;
import java.util.List;
public class PascalTriangleInArraylist {
    public static void main(String[] args) {
        int n = 5; // Number of rows in Pascal's Triangle
        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            List<Integer> l = new ArrayList<>();
            for (int j = 0; j <=i; j++) {
                if (j == 0 || j == i) 
                    l.add(1); // First and last element of every row is 1
                else{
                    l.add(ans.get(i - 1).get(j - 1) + ans.get(i - 1).get(j));
                }
                
            }
            ans.add(l);
        }
        for(int i =2; i < n; i++){
            for(int j = 1; j < i-1; j++){
                    ans.get(i).set(j, ans.get(i-1).get(j-1) + ans.get(i-1).get(j));
            }
        }
        return ans;

            
    }
}
