import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class activityselection {
    
    public static void main(String[] args) {
        int start[]={1,3,0,5,8,5};
        int end[]={2,4,6,7,9,9};
        //sorting
        int activities[][]=new int[start.length][3];
        for(int i=0;i<start.length;i++){
            activities[i][0]=i;
            activities[i][1]=start[i];
            activities[i][2]=end[i];
        }
        Arrays.sort(activities,Comparator.comparingDouble(o->o[2]));

        int maxactivity=0;
        ArrayList<Integer> ans=new ArrayList<>();

        //1st activity
        maxactivity=1;
        ans.add(activities[0][0]);
        int lastend=activities[0][2];
        for(int i=1;i<start.length;i++){
            if(activities[i][1]>=lastend){
                //activity select
                maxactivity=maxactivity+1;
                ans.add(activities[i][0]);
                lastend=activities[i][2];
            }
        }
        System.out.println("max activities are"+ maxactivity);
        for(int i=0;i<ans.size();i++){
            System.out.println("A"  + ans.get(i)+ "");
        }
        System.out.println();
    }
}
