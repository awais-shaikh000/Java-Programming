package DSA_9;

// PREORDER, INORDER AND POSTORDER TRAVERSAL ITERATIVE METHOD
import java.util.*;
public class Binary_Tree_12 {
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
        System.out.println("PREORDER");
        preOrder(a);
        System.out.println("POSTORDER");
        postOrder(a);
        System.out.println("INORDER");
        inOrder(a);
    }

    public static void preOrder(Node root){
        if(root == null)return;
        Stack<Node> st = new Stack<>();
        ArrayList<Integer> arr = new ArrayList<>();
        st.push(root);
        while(st.size()!=0){
            Node top = st.pop();
            arr.add(top.val);

            if(top.right!=null)st.push(top.right);
            if(top.left!=null)st.push(top.left);
        }
        System.out.println(arr);
    }

    public static void postOrder(Node root){

        Stack<Node> st = new Stack<>();
        ArrayList<Integer> arr = new ArrayList<>();
        st.push(root);

        while(st.size()!=0){
            Node top = st.pop();
            arr.add(top.val);

            if(top.left!=null)st.push(top.left);
            if(top.right!=null)st.push(top.right);
        }
        Collections.reverse(arr);
        System.out.println(arr);

    }

    public static void inOrder(Node root){
        Stack<Node> st = new Stack<>();
        ArrayList<Integer> arr = new ArrayList<>();
        Node curr = root;

        while(curr!=null || st.size()!=0){
            if(curr == null){
                Node top = st.pop();
                arr.add(top.val);
                curr = top.right;
            }
            if(curr.left!=null){
                st.push(curr);
                curr = curr.left;
            }else{
                arr.add(curr.val);
                curr = curr.right;
            }
        }
        System.out.println(arr);
    }


}
