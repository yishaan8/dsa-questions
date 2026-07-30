import java.util.LinkedList;
public class Classroom {
    public static void main(String[] args) {
        //create->objects
        LinkedList<Integer> ll =new LinkedList<>();
        //add
        ll.addLast(1);
        ll.addFirst(0);
        ll.addLast(2); 
        System.out.println(ll);
        //remove
        ll.removeLast();
        ll.removeFirst();
        System.out.println(ll);
    }
}
