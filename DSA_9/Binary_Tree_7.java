package DSA_9;

// LEVELS IN A BINARY TREE

public class Binary_Tree_7 {

        //         10
        //        /  \
        //      20    30
        //     / \   /  \
        //   40  50  60  70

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

        int level = level(a);
        System.out.println(level);

    }

    public static int level(Node root){
        if(root == null) return 0;

        int leftLevel = level(root.left);
        int rightlevel = level(root.right);

        return 1+ Math.max(leftLevel, rightlevel);
    }
}