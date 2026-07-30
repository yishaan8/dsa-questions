import java.util.*;
public class question1arraylist {
    

    public static boolean monotonic(ArrayList<Integer>list){
            for(int i=0;i<list.size();i++){
                for(int j=i+1;j<list.size();j++){
                    if(list.get(i)<=list.get(j)){
                        return true;
                    }
            }
    }
    return false;
}
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(3);
        list.add(2);
        System.out.println(monotonic(list));
    }
} 