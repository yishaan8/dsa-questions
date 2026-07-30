import java.util.ArrayList;

public class klevel {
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
    public static void printlevel(Node root,int level,int k){
        if(root==null){
            return ;
        }
        if(level==k){
            System.out.println(root.data+" ");
            return;
        }

        printlevel(root.left, level+1, k);
        printlevel(root.right, level+1, k);
    }

    public static boolean getPath(Node root,int n,ArrayList<Node> path){
        if(root==null){
            return false;
        }
        path.add(root);
        if(root.data==n){
            return true;
        }

        boolean foundleft= getPath(root.left, n, path);
        boolean foudnright=getPath(root.right, n, path);
        if(foudnright || foundleft){
            return true;
        }

        path.remove(path.size()-1);
        return false;
    }

    public static Node lca(Node root,int n1,int n2 ){
        ArrayList<Node> path1= new ArrayList<>();
        ArrayList<Node> path2= new ArrayList<>();

        getPath(root,n1,path1);
        getPath(root,n2,path2);

        //last common ancestor
        int i=0;
        for(;i<path1.size() && i< path2.size();i++){
            if(path1.get(i)!=path2.get(i)){
                break;
            }
        }
        //last equal node
        Node lca=path1.get(i-1);
        return lca;
    }
    public static Node lca2(Node root,int n1,int n2){
        if(root==null){
            return null;
        }
        if(root.data==n1 || root.data==n2){
            return root;
        }   

       Node leftlca= lca2(root.left, n1, n2);
       Node rightlca= lca2(root.right, n1, n2); 
        if(rightlca==null){
            return leftlca;
        }
        if(leftlca==null){
            return rightlca;
        }

        return root;
    }

    public static int lcadist(Node root,int n){
        if(root==null){
            return -1;
        }
        if(root.data==n){
            return 0;
        }
        int left=lcadist(root.left, n);
        int right=lcadist(root.right, n);
        
        if(left==-1 && right==-1){
            return -1;
        }else if(left==-1){
            return right+1;
        }else{
            return left+1;
        }
    }

    public static int mindist(Node root,int n1,int n2){
        Node lca=lca2(root, n1, n2);
       int dist1= lcadist(lca,n1);
       int dist2=lcadist(lca,n2);

       return dist1+dist2;
    }

    public static int kancestor(Node root,int n,int k){
        if(root==null){
            return -1;
        }
         if(root.data==n){
            return 0;
         }
        int leftdist=kancestor(root.left, n, k);
        int rightdist=kancestor(root.right, n, k);

        if(leftdist==-1 && rightdist==-1){
            return -1;
        }

        int max=Math.max(leftdist, rightdist);
        if(max+1==k){
            System.out.println(root.data);
        }
        return max+1;
    }

    public static int transform(Node root){
        if(root==null){
            return 0;
        }
     int  leftchild =  transform(root.left);
     int rightchild = transform(root.right);

     int data=root.data;
     int newleft=root.left==null ? 0:root.left.data;
     int newright=root.right==null?0:root.right.data;
     root.data=newleft+rightchild+leftchild+newright;
     return data;
    }

    public static void preorder(Node root){
        if(root==null){
            return;
        }
        System.out.print(root.data+ " ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void main(String[] args) {
        Node root=new Node(1);
        root.left=new Node(2);
        root.right=new Node(3);
        root.left.left=new Node(4);
        root.left.right=new Node(5);
        root.right.left=new Node(6);
        root.right.right= new Node(7);
        transform(root);
        preorder(root);
        
    }
}
