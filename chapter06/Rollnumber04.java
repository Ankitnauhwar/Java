public class Rollnumber04 {
    public static void main(String[] args) {
        //print roll number less than 35;
        int[] rollnumber = {34, 45, 23, 56, 12, 67, 89, 34};
        for (int i = 0; i < rollnumber.length; i++) {
            if(rollnumber[i]<35){
                System.out.println(rollnumber[i]);
            }
        }
    }
}
