package DSA_9;

// PREORDER ... INORDER ... POSTORDER

        //         10
        //        /  \
        //      20    30
        //     / \   /  \
        //   40  50  60  70

public class Binary_Tree_8 {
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

        preorder(a);
        System.out.println();
        inorder(a);
        System.out.println();
        postorder(a);
       

    }


    public static void preorder(Node root){
        if(root == null) return;
        System.out.print(root.val + " "); 
        preorder(root.left);
        preorder(root.right);
    }

    public static void postorder(Node root){
        if(root == null) return;

        postorder(root.left);
        postorder(root.right);

        System.out.print(root.val + " ");

    }

    public static void inorder(Node root){
        if(root == null) return;

        inorder(root.left);
        System.out.print(root.val + " ");
        inorder(root.right);

    }
}
