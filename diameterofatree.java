public class diameterofatree {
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
    public static int height(Node root){
        if(root==null){
            return 0;
        }
        int lh=height(root.left);
        int rh=height(root.right);
       int rooth = Math.max(lh, rh)+1;
       return rooth;
    }
    public static int diameter2(Node root){
        if(root==null){
            return 0;
        }
        int ldia= diameter2(root.left);
        int rdia=diameter2(root.right);
        int leftht=height(root.left);
        int rheight=height(root.right);
        int self=leftht+rheight+1;
        return Math.max(self,Math.max(rdia, ldia)); 

    }
    static class Info{
        int dia;
        int ht;

        public Info(int dia,int ht){
            this.dia=dia;
            this.ht=ht;
        }
    }
    public static Info diameter(Node root){
        if(root==null){
            return new Info(0, 0);
        }
        Info leftinfo=diameter(root.left);
        Info rightinfo=diameter(root.right);

        int diam=Math.max(leftinfo.dia,Math.max(rightinfo.dia,leftinfo.ht+rightinfo.ht+1));
        int finalht=Math.max(leftinfo.ht, rightinfo.ht)+1;

        return new Info(diam, finalht);
    }
    public static void main(String[] args) {
        Node root=new Node(1);
        root.left=new Node(2);
        root.right=new Node(3);
        root.left.left=new Node(4);
        root.left.right=new Node(5);
        root.right.left=new Node(6);
        root.right.right= new Node(7);
        System.out.println(diameter(root).dia);

    }
}
