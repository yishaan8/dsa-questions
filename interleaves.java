import java.util.*;
import java.util.LinkedList;
public class interleaves {
    public static void interleav(Queue<Integer>q){
        Queue<Integer>fisrthalf= new LinkedList<>();
        int size=q.size();

        for(int i=0;i<size/2;i++){
            fisrthalf.add(q.remove());
        }
        while(!fisrthalf.isEmpty()){
            q.add(fisrthalf.remove());
            q.add(q.remove());
        }
    }

    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        q.add(7);
        q.add(8);
        q.add(9);
        q.add(10);
        interleav(q);
        while(!q.isEmpty()){
            System.out.print(q.remove()+" ");
        }
        System.out.println();
    }
}
