package DSA_9;

// SIZE OF A TREE

public class Binary_Tree_2 {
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

        int size = size(a);
        System.out.println("Size : " + size);
    }

    public static int size(Node root){
        if(root == null) return 0;
        int leftSize = size(root.left);
        int rightSize = size(root.right);

        return 1+leftSize+rightSize;
    }
}
