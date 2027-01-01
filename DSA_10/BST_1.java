package DSA_10;

// MAXIMUM AND MINIMUM IN BINARY SEARCH TREE

class Node{
    int val;
    Node right;
    Node left;
    Node(int val){
        this.val = val;
    }
}

public class BST_1{
    public static void main(String[] args) {
        //         40
        //        /  \
        //      20    60
        //     / \   /  \
        //   10  30 50  70

        Node a = new Node(40);
        Node b = new Node(20);
        Node c = new Node(60);
        Node d = new Node(10);
        Node e = new Node(30);
        Node f = new Node(50);
        Node g = new Node(70);

        a.left = b;
        a.right = c;
        b.left = d;
        b.right = e;
        c.left = f;
        c.right = g;

        int max = maximum(a);
        System.out.println("Maximum : " + max);
        int min = minimum(a);
        System.out.println("Minimum : " + min);
    }

    public static int minimum(Node root){
        Node temp = root;
        while(temp.left!=null){
            temp = temp.left;
        }
        return temp.val;
    }
    public static int maximum(Node root){
        Node temp = root;
        while(temp.right!=null){
            temp = temp.right;
        }
        return temp.val;
    }
}