import java.util.ArrayList;

public class practicelist {
    public static void main(String[] args) {
     ArrayList<ArrayList<Integer>> list= new ArrayList<>();
      ArrayList<Integer> m1=new ArrayList<>();

      m1.add(2);
      m1.add(4);

      list.add(m1);

      ArrayList<Integer> m2=new ArrayList<>();
      m2.add(5);
      m2.add(6);

      list.add(m2);

      //printing ka kaam
      for(int i=0;i<list.size();i++){
        ArrayList<Integer> currlist=list.get(i);
        for(int j=0;j<currlist.size();j++){
            System.out.print(currlist.get(j)+" ");
        }
        System.out.println();
      }
    }
}
