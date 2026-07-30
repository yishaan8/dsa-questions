import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class indiancoins {
    
    public static void main(String[] args) {
        Integer coins[]={1,2,5,10,20,50,100,500,2000};
        int count=0;
        int amount=590;
        ArrayList<Integer> ans = new ArrayList<>();
        Arrays.sort(coins,Comparator.reverseOrder());

        for(int i=0;i<coins.length;i++){
            if(coins[i]<= amount){
                while (coins[i]<=amount) {
                    count++;
                    ans.add(coins[i]);
                    amount=amount-coins[i];
                }
            }
        }
        System.out.println("total min coins used is "+count);
        for(int i=0;i<ans.size();i++){
            System.out.print(ans.get(i)+" ");
        }
        System.out.println();
    }
}
