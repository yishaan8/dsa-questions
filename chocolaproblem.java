import java.util.*;
public class chocolaproblem {
    public static void main(String[] args) {
        int n=4; int m=6;
        Integer costVer[]={2,1,3,1,4};
        Integer costhor[]={4,1,2};

        Arrays.sort(costVer,Collections.reverseOrder());
        Arrays.sort(costhor,Collections.reverseOrder());

        int h=0,v=0;
        int hp=1,vp=1;
        int cost=0;
        while(h<costhor.length && v<costVer.length){
            //vertical cost<hor cost
            if(costVer[v]<=costhor[h]){ //horizontal cut
                cost+=(costhor[h]*vp);
                hp++;
                h++;
            }else{
                cost+=(costVer[v]*hp);
                vp++;
                v++;
            }
        }
        while(h<costhor.length){
            cost+=(costhor[h]*vp);
                hp++;
                h++;
        }
        while(v<costVer.length){
            cost+=(costVer[v]*hp);
                vp++;
                v++;
        }
        System.out.println("min cost of cuts = "+cost);
    }
}
