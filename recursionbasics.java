public class recursionbasics {
    public static void printDec(int n){
        if(n==1){
            System.out.println(n);
            return;
        }
        System.out.println(n+" ");
        printDec(n-1);

    }
    public static void printInc(int n){
        if(n==1){
            System.out.println(n+" ");
            return;
        }
        printInc(n-1);
        System.out.println(n);
    }

    public static int printFact(int n){
        if(n==0){
            return 1;
        }
        int fnm1=printFact(n-1);
        int fn=n*fnm1;
        return fn;
        
    }
    public static int printsum(int n){
        if(n==1){
            return 1;
        }
         int sumnm1=printsum(n-1);
         int sumn=n+sumnm1;
         return sumn;

    }

    public static int fibonaaci(int n){
        if(n==0){
            return 0;
        }
        else if(n==1){
            return 1;
        }
       int fibnm1=fibonaaci(n-1);
        int fibm2=fibonaaci(n-2);
        int fibn=fibnm1+fibm2;
        return fibn;
    }

    public static boolean isSorted(int arr[],int i){
        if(i==arr.length-1){
            return true;
        }
        if(arr[i]>arr[i+1]){
            return false;
        }

         return isSorted(arr, i+1);
    }


    public static int firstOccurence(int arr[],int i,int key){
        if(i==arr.length-1){
            return -1;
        }
        if(arr[i]==key){
            return i;
        }
       return firstOccurence(arr, i+1, key);
        
    }

    public static int lastOccurence(int arr[],int i,int key){
        if(i==arr.length-1){
            return -1;
        }
        int isFound=lastOccurence(arr, i+1, key);
        if(isFound==-1 && arr[i]==key){
            return i;
        }
        
        return isFound;
    }

    public static int pow(int x,int n){
        if(n==0){
            return 1;
        }
        int powm1=pow(x, n-1);
        int pown=x*powm1;
        return pown;
    }

    public static int optimizedpow(int a ,int n){
        if(n==0){
            return 1;
        }
        int halfpower=optimizedpow(a, n/2);
        int halfpowersq=halfpower*halfpower; 
        if(n%2!=0){
            halfpowersq=a*halfpowersq;
        } 
        return halfpowersq;
    }
    public static int tilingproblem(int n){
        if(n==0||n==1){
            return 1;
        }
        //kaam
        //vertical choice
        int verticaltiles=tilingproblem(n-1);
        //horizontal choice
        int horizontaltiles=tilingproblem(n-2);

        int total=verticaltiles+horizontaltiles;
        return total;
    }

    public static void removeduplicates(String str, int idx,StringBuilder newStr,boolean map[]){
        if(idx==str.length()){
            System.out.println(newStr);
            return;
        }
        //Kaam
        char currchar=str.charAt(idx);
        if(map[currchar-'a']==true){
            //duplicate
            removeduplicates(str, idx+1, newStr, map);
        }else{
            map[currchar-'a']=true;
            removeduplicates(str, idx+1, newStr.append(currchar), map);
        }
    }

    public static int friendsPair(int n){
        if(n==1||n==2){
            return n;
        }
        //Single
        int fnm1=friendsPair(n-1);
        //pair
        int fnm2=friendsPair(n-2)*(n-1);

        int totalways=fnm1+fnm2;
        return totalways;
    }
    public static void binarystrings(int n,int lastplace,String str){
        if(n==0){
            System.out.println(str);
            return;
        }
        //kaam
        if(lastplace==0){
            binarystrings(n-1, 0, str+"0");
            binarystrings(n-1, 1, str+"1");
        }
        else{
            binarystrings(n-1, 0, str+"0");
        }
    }


    public static void main(String[] args) {
        int arr[]={8,3,6,9,10,2,3};
        int n=5;
        binarystrings(3, 0, "");
    }
}
