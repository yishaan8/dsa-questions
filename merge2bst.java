import java.util.ArrayList;

public class merge2bst {
    static class Node{
        int data;
        Node right;
        Node left;

        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
     
       }
    }
    public static void getinorder(Node root,ArrayList<Integer>inorder){
        if(root==null){
            return;
        }
        getinorder(root.left, inorder);
        inorder.add(root.data);
        getinorder(root.right, inorder);
    }

    public static Node createbst(ArrayList<Integer> arr,int st,int end){
        if(st>end){
            return null;
        }
        int mid=(st+end)/2;
        Node root=new Node(arr.get(mid));
        root.left=createbst(arr, st, mid-1);
        root.right=createbst(arr, mid+1, end);
        return root;
    }
    public static void preorder(Node root){
        if(root==null){
            return;
        }
        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }

    public static Node merge(Node root1,Node root2){
        //step1
        ArrayList<Integer> arr1=new ArrayList<>();
        getinorder(root1,arr1);
        //step2
         ArrayList<Integer> arr2=new ArrayList<>();
        getinorder(root2, arr2);
        //step 3
        int i=0,j=0;
        ArrayList<Integer> finalarr=new ArrayList<>();
        while(i<arr1.size() && j<arr2.size()){
            if(arr1.get(i)<arr2.get(j)){
                finalarr.add(arr1.get(i));
                i++;
            }else{
                finalarr.add(arr2.get(j));
                j++;
            }
        }

        while(i<arr1.size()){
            finalarr.add(arr1.get(i));
            i++;
        }
        while(j<arr2.size()){
            finalarr.add(arr2.get(j));
            j++;
        }

        //sorted to final bst
        return createbst(finalarr, 0, finalarr.size()-1);
    }
    public static void main(String[] args) {
        Node root1=new Node(2);
        root1.left=new Node(1);
        root1.right=new Node(4);


        Node root2=new Node(9);
        root2.left=new Node(3);
        root2.right=new Node(12); 

        Node root=merge(root1, root2);
        preorder(root);

    }
}
