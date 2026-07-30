import java.util.Scanner;
import java.util.Arrays;
public class anagrams {
    public static void main(String[] args) {
        String str;
        Scanner sc =new Scanner(System.in);
        str=sc.nextLine();
        char chararray1[]=str.toCharArray();
        String str1;
        Scanner sc =new Scanner(System.in);
        str1=sc.nextLine();
        char chararray2[]=str.toCharArray();


        Arrays.sort(chararray1);
        Arrays.sort(chararray2);
        String sortedstr=new String(chararray1);
        String sortedstr1=new String(chararray2);
        
    }
}
