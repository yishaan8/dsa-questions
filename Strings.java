public class Strings {
    

    public static boolean palindrome(String str){
        for(int i=0;i<str.length()/2;i++){
            if(str.charAt(i)!=str.charAt(str.length()-1-i)){;
            return false;
        }
        }
        return true;
    }

    public static float getshortest(String str){
            int x=0;
            int y=0;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)=='N'){
                y++;
            }
           else if(str.charAt(i)=='E'){
                x++;
            }
           else if(str.charAt(i)=='S'){
                y--;
            }
           else if(str.charAt(i)=='W'){
                x--;
            }
        }
        int X2=x*x;
        int Y2=y*y;
        int displacement=X2+Y2;
        return (float)Math.sqrt(displacement);
    }
    public static String touppercase(String str){
        StringBuilder sb = new StringBuilder("");
         
        //fisrt letter
        char ch=Character.toUpperCase(str.charAt(0));
        sb.append(ch);
        for(int i=1;i<str.length();i++){
            if(str.charAt(i)==' ' && i<str.length()-1){
                sb.append(str.charAt(i));
                i++;
                sb.append(Character.toUpperCase(str.charAt(i)));
            }else{
                sb.append(str.charAt(i));
            }
        }
       String str1=sb.toString();
       return str1;
    }

    public static String stringcompression(String str){
        String newstr="";
        for(char i=0;i<str.length();i++){
            Integer count=1;
           while (i<str.length()-1 && str.charAt(i)==str.charAt(i+1)) {
            count++;
            i++;
           }
           newstr+= str.charAt(i);
           if(count>1){
            newstr+=count.toString();
           }
        }
        return newstr;
    }


    public static void main(String[] args) {
       String str="aaabbcccdd";
       System.out.println(stringcompression(str));

    }
}
