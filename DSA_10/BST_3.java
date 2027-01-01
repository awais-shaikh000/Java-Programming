package DSA_10;

// FLATTEN BINARY TREE OR BST USING MORRIS TRAVERSAL

public class BST_3 {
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

        Node temp = a;
        while(temp.right != null){
            System.out.print(temp.val+ " ");
            temp = temp.right;
        }
        System.out.print(temp.val);

        System.out.println();
        flatten(a);

        temp = a;
        while(temp.right != null){
            System.out.print(temp.val + " ");
            temp = temp.right;
        }
        System.out.print(temp.val);
    }

    public static void flatten(Node root){
        Node curr = root;

        while(curr != null){
            if(curr.left !=null){
                Node pred = curr.left;
                while(pred.right!=null && pred.right != curr.right){
                    pred = pred.right;
                }

                if(pred.right == null){
                    pred.right = curr.right;
                    curr.right = curr.left;
                    curr.left = null;
                    curr = curr.right;
                }
            }else{
                curr = curr.right;
            }
        }
    }
}
