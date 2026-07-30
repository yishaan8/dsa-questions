import java.util.*;
public class iterator {
    
    public static void main(String[] args) {
        HashSet<String>cities=new HashSet<>();
        cities.add("Delhi");
        cities.add("Mumbai");
        cities.add("Noida");
        cities.add("Goa");

        Iterator it= cities.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
