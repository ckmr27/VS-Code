import java.util.*;
public class container_loading{
    public static void main(String[] args){
        int w[]={4,8,1,5,12};
        int capacity=20;
        Arrays.sort(w);
        int sum=0;
        int count=0;
        for(int i=0;i<w.length;i++){
            if(sum+w[i]<=capacity){
                sum+=w[i];
                count++;
            }
        }
        System.out.println("Items Loaded= "+count);
        System.out.println("Total Weight= "+sum);
    }
}       