package DSA_9;

// MAXIMUM IN A BINARY TREE

public class Binary_Tree_5 {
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

        int max = maximum(a);
        System.out.println(max);
    }
    public static int maximum(Node root){
        if(root == null) return Integer.MIN_VALUE;

        int maxSub = Math.max(maximum(root.left), maximum(root.right));

        return Math.max(root.val, maxSub);
    }
}
