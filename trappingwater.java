import java.util.*;
public class trappingwater {
    public static int trapwater(int height[]){
        int  n=height.length;
        //calculate max left boundary
          int leftmax[]= new int[n];
        leftmax[0]=height[0];
        for(int i=1;i<n;i++){
            leftmax[i]=Math.max(height[i],leftmax[i-1]);
        }
        //calculate right max boundary
        int rightmax[]= new int[n];
        rightmax[n-1]=height[n-1];
        for(int i= n-2;i>=0;i--){
            rightmax[i]=Math.max(height[i],rightmax[i+1]);
        }
        int trappedwater=0;
        //loop
        for(int i=0;i<n;i++){
             //water level=min(max left boudnary,max right boundary)
           int waterLevel= Math.min(leftmax[i],rightmax[i]);
           //trapped water=(water level - height of bar) * width
           trappedwater+= waterLevel-height[i];
        }
        return trappedwater;
        
    }
    


public static void main(String args[]){
    int height[]={4,2,0,6,3,2,5};
    System.out.println(trapwater(height));
}
}