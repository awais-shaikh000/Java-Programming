package DSA_6;

// PRINTING OF LINKED LIST

// class Node{
//     Node next;
//     int val;
//     Node(int val){
//         this.val = val;
//     }
// }
public class Linked_List_1{

    public static void DisplayRec(Node head){
        Node temp = head;

        if(temp == null){
            return;
        }
        
        System.out.print(temp.val + " ");
        DisplayRec(temp.next);
    }

    public static void Display(Node head){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
    }

    public static int get(Node head, int idx){
        Node temp = head;
        for(int i=0 ; i<idx ; i++){
            temp = temp.next;
        }
        return temp.val;
    }
    public static void main(String[] args) {
        Node n1 = new Node(5);
        Node n2 = new Node(10);
        Node n3 = new Node(15);
        Node n4 = new Node(20);
        Node n5 = new Node(25);

        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;
        n5.next = null;

        Display(n1); // Simple Printing
        System.out.println();
        DisplayRec(n1); // Printing using Recursion
        System.out.println();
        System.out.println(get(n1, 3));

    }
}

    