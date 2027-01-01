package DSA_10;

// DELETE BODE IN BST (0 CHILD NODES)

import java.util.*;
public class BST_4 {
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

        delete(a, 10);

        bfs(a);

    }

    public static Node delete(Node root, int target){
        if(root.val == target) return null;

        if(root.val > target){
            root.left = delete(root.left, target);
        }else{
            root.right = delete(root.right, target);
        }
        return root;
    }

    public static void bfs(Node root){
        Queue<Node> q = new LinkedList<>();

        q.add(root);
        while(q.size() != 0){
            Node front = q.remove();
            System.out.print(front.val + " ");
            if(front.left!=null)q.add(front.left);
            if(front.right!=null)q.add(front.right);
        }
        System.out.println();
    }
}
