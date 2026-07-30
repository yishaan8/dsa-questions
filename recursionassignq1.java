public class recursionassignq1 {
    
    public static void printidx(int arr[],int key,int idx){
        // base case
        if(idx==arr.length){
            return;
        }

        printidx(arr, key,idx);
        
        if(arr[idx]==key){
            System.out.println(idx);
        }
        printidx(arr, key, idx+1);
    }
    //recursion q3
    public static void lengthstring(String str,int count,int i){
        if(str.charAt(i)==' '){
            return;
        }
       
        lengthstring(str, count, i+1);
         count+=1;
        System.out.println(count);
    }
    public static void main(String[] args) {
        int arr[]={3,2,4,5,6,2,7,2,2};
        String str="ishaan";
        int key=2;
      lengthstring(str,0, 0);
    }
}   
