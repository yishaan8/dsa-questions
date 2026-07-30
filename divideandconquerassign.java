public class divideandconquerassign {

    public static void printArr(String arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    
    public static void mergeSort(String arr[],int si,int ei){
        //base case
        if(si>=ei){
            return;
        }
        int mid=si+(ei-si)/2;
        mergeSort(arr, si, mid);
        mergeSort(arr, mid+1, ei);
        merge(arr, si, ei, mid);
    }
     public static void merge(String arr[],int si,int ei,int mid){
        int temp[]=new int[ei-si+1];
        int k=0;
        int i=si;
        int j=mid+1;
        while(i<=mid && j<=ei){
            if(arr.c[i]<arr[j]){
                temp[k]=arr[i];
                i++;
                k++;
            }
            else{
                temp[k]=arr[j];
                k++;
                j++;
            }
        }
        while(i<=mid){
            temp[k++]=arr[i++];
        }
        while(j<=ei){
            temp[k++]=arr[j++];
        }
        for(k=0,i=si;k<temp.length;i++,k++){
            arr[i]=temp[k];
        }
     }

    public static void main(String[] args) {
        String arr[]={"sun","earth","mars","mercury"};
        mergeSort(arr, 0, arr.length-1);
        printArr(arr);
    }
}
