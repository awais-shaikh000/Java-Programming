package DSA_9;
import java.util.LinkedList;
import java.util.Queue;
        //         10
        //        /  \
        //      20    30
        //     / \   /  \
        //   40  50  60  70
        //         \
        //          80

        // TO PRINT
        // 10
        // 20 30
        // 40 50 60 70
        // 80

class pair{
    Node node;
    int lvl;
    pair(Node node, int lvl){
        this.node = node;
        this.lvl = lvl;
    }
}

public class Binary_Tree_10 {
    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);
        Node f = new Node(60);
        Node g = new Node(70);
        Node h = new Node(80);

        a.left = b;
        a.right = c;
        b.left = d;
        b.right = e;
        c.left = f;
        c.right = g;
        e.right = h;
        Queue<pair> q  = new LinkedList<>();
        if(a!=null) q.add(new pair(a, 0));

        display(a, q);
    }

    public static void display(Node root, Queue<pair> q){

        int currLevel = 0;
        while(q.size()!=0){
            pair front = q.remove();

            if(front.lvl != currLevel){
                currLevel = front.lvl;
                System.out.println();
            }
            System.out.print(front.node.val+ " ");
            if(front.node.left!=null)q.add(new pair(front.node.left, front.lvl + 1));
            if(front.node.right!=null)q.add(new pair(front.node.right, front.lvl + 1));
        }
    }
}
