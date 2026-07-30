import java.util.ArrayList;

public class parisum {

    public static boolean parisum1(ArrayList<Integer> list,int sum){
        for(int i=0;i<list.size();i++){
            for(int j=i+1;j<list.size();j++){
                int currsum=list.get(i)+list.get(j);
                if(currsum==sum){
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean parisumoptimized(ArrayList<Integer> list,int sum){
        int lp=0;
        int rp=list.size()-1;
        while (lp<rp) {
            //case1
        if(list.get(lp)+list.get(rp)==sum){
                return true;
        } else if(list.get(rp)+list.get(lp)>sum){
            rp--;
        }
        else{
            lp++;
        }
    }
    return false;
}
    public static void main(String[] args) {
        ArrayList<Integer> list= new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        int target=5;
       System.out.println(parisumoptimized(list, target));
    }
}
