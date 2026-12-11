import java.util.ArrayList;
import java.util.*;
public class twopointerapproach {
    public static int RainwaterStore(ArrayList<Integer> heigth) {
        int maxwater = 0;
        int leftPpointer = 0;
        int rightpointer = heigth.size() -1 ;
        while(leftPpointer < rightpointer){
             int ht = Math.min(heigth.get(leftPpointer), heigth.get(rightpointer));
            int width = rightpointer - leftPpointer ;
            int currentWater = ht * width;
            maxwater = Math.max(currentWater, maxwater);

            if(leftPpointer < rightpointer){
                leftPpointer ++;
            }else{
                rightpointer -- ;
            }
           
        }
        return maxwater;
    }
     public static void main(String[] args){
    ArrayList <Integer> height = new ArrayList<>();
        height.add(1);
        height.add(8);
        height.add(6);
        height.add(2);
        height.add(5);
        height.add(4);
        height.add(8);
        height.add(3);
        height.add(7);

        System.out.println( RainwaterStore(height));
     }
}
