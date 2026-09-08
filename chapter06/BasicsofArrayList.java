import java.util.ArrayList;
public class BasicsofArrayList {
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>(5);
        list.add(0,23);//initialization of Array list
        list.add(1,45);
        list.add(2,67);
        list.add(3,79);
        list.add(4,91);
        System.out.print( "The size of ArrayList: " + list.size());
        System.out.println();
        System.out.print(list);
        // for(int i = 0; i <= 4; i++){
        //     System.out.print(list.get(i) + " ");
        //}
        System.out.println();
        list.set(2,678);//update the value at index 2
        System.out.println(list);

        list.add(454);//add element at the end of the list or push element in the list
        System.out.println(list);
        //for(int i = 0; i <= list.size() - 1; i++){
          //  System.out.print(list.get(i) + " ");
        
        //}

    }
}
