public class oddandeven {
    
public static void oddeven(int n){
    int bitmask=1;
    if((n & bitmask)==0){
        //even number
        System.out.println("even number");
    }else{
        System.out.println("Number is odd");
    }
}

public static int getithbit(int n, int i){
    int bitmask=1<<i;
    if((n&bitmask)==0){
        return 0;
    }else{
        return 1;
    }

}
public static int seithbit(int n, int i){
    int bitmask=1<<i;
    return n|bitmask;
}
public static int clearithbit(int n, int i){
    int bitmask=~(1<<i);
    return n&bitmask;
}
public static int updateithbit(int n,int i,int newbit){
    // if(newbit==0){
    //     return clearithbit(n, i);
    // }else{
    //     return seithbit(n, i);
    // }

     n=clearithbit(n, i);
    int bitmask=newbit<<i;
    return n|bitmask;
}
public static int clearibits(int n,int i){
    int bitmask=-1<<i;
    return n & bitmask;
}
    public static void main(String[] args) {
       System.out.println(clearibits(15, 2));
    }
}
