import java.util.ArrayList;

public class ArrayListRemove {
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

        list.remove(4);
        System.out.println();
        System.out.print(list);
}
}
