public class divideconquer {
    public static int searchinsorted(int arr[],int target,int si,int ei){
        //base case
        if(si>ei){
            return -1;
        }
        //kaam
        int mid=si+(ei-si)/2;


        //case FOUND
        if(arr[mid]==target){
            return mid;
        }
        //mid on L1
        if(arr[si]<=arr[mid]){
            //case a :left
            if(arr[si]<=target&&target<=arr[mid]){
                return searchinsorted(arr, target, si, mid-1);
            }else{
                //case b
               return searchinsorted(arr, target, mid+1, ei);
            }
        }
        //mid on L2
        //else
        else{
            //case c:right
            if(arr[mid]<=target && target <=arr[ei]){
                return searchinsorted(arr, target,mid+1, ei);
            }else{
                return searchinsorted(arr, target, si, mid-1);
            }

            }
        }

    
    public static void main(String[] args) {
        int arr[]={4,5,6,7,0,1,2};
        int target=0;
       int taridx= searchinsorted(arr, target, 0,arr.length-1);
       System.out.println(taridx);

    }
}
