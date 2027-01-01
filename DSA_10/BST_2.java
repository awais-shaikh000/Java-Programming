package DSA_10;

// INORDER TRAVERSAL USING MORRIS TRAVERSAL
// IT USES O(1) AUXILIARY SPACE AND O(N) TIME COMPLEXITY

public class BST_2 {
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

        Node curr = a;

        while(curr!=null){
            if(curr.left != null){
                Node pred = curr.left;
                while(pred.right != null && pred.right!=curr){
                    pred = pred.right;
                }
                if(pred.right == null){
                    pred.right = curr;
                    curr = curr.left;
                }else{
                    pred.right = null;
                    System.out.print(curr.val + " ");
                    curr = curr.right;
                }
            }else{
                System.out.print(curr.val + " ");
                curr = curr.right;
            }
        }


    }
}
