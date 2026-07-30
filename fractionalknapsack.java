import java.util.Arrays;
import java.util.Comparator;

public class fractionalknapsack {
    public static void main(String[] args) {
        int val[]={60,100,120};
        int wt[]={10,20,30};
        int W=50;
        double ratio[][]=new double[val.length][2];
        //0th column=index ,1th-> ratio
        for(int i=0;i<val.length;i++){
            ratio[i][0]=i;
            ratio[i][1]=val[i]/(double)wt[i];

        }
        //ascending order
        Arrays.sort(ratio,Comparator.comparingDouble(o->o[1]));
        int capacity=W;
        int finalval=0;
        for(int i=ratio.length-1;i>=0;i--){
            int idx= (int)ratio[i][0];
            if(capacity>=wt[idx]){ //inlcude full item
                finalval+=val[idx];
                capacity-=wt[idx];
            }else{ //iclude fractional item
                finalval+=(ratio[i][1]*capacity);
                capacity=0;
                break;
            }
        }
        System.out.println("final value is = "+ finalval);
    }
}
