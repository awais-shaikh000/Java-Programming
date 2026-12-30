package DSA_9;

// SUM OF VALUES OF BINARY TREE

public class Binary_Tree_3 {
    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);
        Node f = new Node(60);
        Node g = new Node(70);

        a.left = b;
        a.right = c;
        b.left = d;
        b.right = e;
        c.left = f;
        c.right = g;

        int sum = sum(a);
        System.out.println(sum);
    }

    public static int sum(Node root){
        if(root == null) return 0;

        int leftSum = sum(root.left);
        int rightSum = sum(root.right);

        return root.val + leftSum + rightSum;   
    }
}
