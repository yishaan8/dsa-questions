import java.util.*;
public class brutecontainerwithmostwater {
    
    // public static int storewater(ArrayList<Integer> height){
    //     int maxWater=0;

    //     for(int i=0;i<height.size();i++){
    //         for(int j=i+1;j<height.size();j++){
    //            int hi=Math.min(height.get(i),height.get(j));
    //             int width=j-i;
    //             int currwater=hi*width;
    //             maxWater=Math.max(maxWater, currwater);
    //         }
    //     }
    //     return maxWater;
    // }

    //2pointer Approach
    public static int storewater(ArrayList<Integer> height){
        int maxWater=0;
        int lp=0;
        int rp=height.size()-1;
        while(lp<rp){
            //calculate water area
            int ht=Math.min(height.get(lp),height.get(rp));
            int width=rp-lp;
            int currwater=ht*width;
            maxWater=Math.max(maxWater, currwater);
            //update ptr
            if(height.get(lp)<height.get(rp)){
                lp++;
            }
            else{
                rp--;
            }
        }
        return maxWater;
    }

    public static void main(String[] args) {
        ArrayList<Integer> height=new ArrayList<>();
        height.add(1);
        height.add(8);
        height.add(6);
        height.add(2);
        height.add(5);
        height.add(4);
        height.add(8);
        height.add(3);
        height.add(7);
        System.out.println(storewater(height));
    }
}
