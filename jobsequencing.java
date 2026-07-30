import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
public class jobsequencing {
    
    static class Job{
        int deadline;
        int profit;
        int id; //0,1,2,3,4

        public Job(int i,int d,int p){
            id=i;
            deadline=d;
            profit=p;
        }
    }
    public static void main(String[] args) {
        int jobsinfo[][]={{4,20},{1,10},{1,40},{1,30}};

        ArrayList<Job>jobs=new ArrayList<>();

        for(int i=0;i<jobsinfo.length;i++){
            jobs.add(new Job(i,jobsinfo[i][0],jobsinfo[i][1]));
        }
        Collections.sort(jobs,(a,b)->b.profit-a.profit); //descending order of profit

        ArrayList<Integer> seq= new ArrayList<>();
        int time=0;
        for(int i=0;i<jobs.size();i++){
            Job curr=jobs.get(i);
            if(curr.deadline>time){
                seq.add(curr.id);
                time++;
            }
        }
        System.out.println("max jobs are = "+seq.size());
        for(int i=0;i<seq.size();i++){
            System.out.print(seq.get(i)+" ");
        }
        System.out.println();
    }
}
