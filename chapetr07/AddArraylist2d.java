import java.util.ArrayList;
import java.util.List;

public class AddArraylist2d {
    public static void main(String[] args){
        List<Integer> a = new ArrayList<>();
        a.add(1); a.add(2); a.add(3);
        List<Integer> b = new ArrayList<>();
        b.add(4); b.add(5); 
        List<Integer> c = new ArrayList<>();
        c.add(6); c.add(7); c.add(8);
        List<List<Integer>> l = new ArrayList<>();
        l.add(a); l.add(b); l.add(c);
        for(int i = 0; i < l.size(); i++){
                for(int j = 0; j < l.get(i).size(); j++){
                    System.out.print(l.get(i).get(j) + " ");
                }
                System.out.println();
            
        }
       

    }
}
