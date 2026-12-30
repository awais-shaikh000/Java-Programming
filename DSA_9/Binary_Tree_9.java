package DSA_9;

import java.util.LinkedList;
import java.util.Queue;

        //         10
        //        /  \
        //      20    30
        //     / \   /  \
        //   40  50  60  70
        
public class Binary_Tree_9 {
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

        Queue<Node> q = new LinkedList<>();
        if(a!=null) q.add(a);

        bfs(a, q);
    }
    public static void bfs(Node root, Queue<Node> q){

        while(q.size()!=0){
            Node front = q.remove();
            System.out.print(front.val + " ");

            if(front.left!=null) q.add(front.left);
            if(front.right!=null) q.add(front.right);

        }  
        System.out.println();    
    }
}
