package DSA_9;

// MINIMUM IN A BINARY TREE

public class Binary_Tree_6 {
    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(5);
        Node f = new Node(60);
        Node g = new Node(70);

        a.left = b;
        a.right = c;
        b.left = d;
        b.right = e;
        c.left = f;
        c.right = g;

        int min = minimum(a);
        System.out.println(min);
    }
    public static int minimum(Node root){
        if(root == null) return Integer.MAX_VALUE;

        int minSub = Math.min(minimum(root.left), minimum(root.right));

        return Math.min(root.val, minSub);
    }
}
