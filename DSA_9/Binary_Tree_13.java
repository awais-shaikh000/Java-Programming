package DSA_9;

class quad{
    int min;
    int max;
    int size;
    int sum;
    quad(int min, int max, int size, int sum){
        this.min = min;
        this.max = max;
        this.sum = sum;
        this.size = size;
    }
}

public class Binary_Tree_13 {
    public static void main(String[] args) {
        //         10
        //        /  \
        //      20    30
        //     / \   /  \
        //   40  50  60  70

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

        quad all = checkAll(a);
        int min = all.min;
        int max = all.max;
        int sum = all.sum;
        int size = all.size;
        System.out.println("Min :" + min);
        System.out.println("Max :" + max);
        System.out.println("Sum :" + sum);
        System.out.println("Size :" + size);


    }

    public static quad checkAll(Node root){
        if(root == null) return new quad(Integer.MAX_VALUE, Integer.MIN_VALUE, 0, 0);

        quad left = checkAll(root.left);
        quad right = checkAll(root.right);

        return new quad(Math.min(root.val, Math.min(left.min, right.min)),
            Math.max(root.val, Math.max(left.max, right.max)), 
            1+left.size+right.size,
            root.val+left.sum+right.sum);
    }
}
