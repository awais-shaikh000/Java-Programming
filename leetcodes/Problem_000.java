package leetcodes;

public class Problem_000 {
    public static void main(String[] args) {
        Node head = new Node(5);
        Node n2 = new Node(10);
        Node n3 = new Node(15);
        Node n4 = new Node(20);
        Node n5 = new Node(25);
        Node n6 = new Node(30);
        Node n7 = new Node(35);

        head.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;
        n5.next = n6;
        n6.next = n7;
        n7.next = null;

        head = reverseBetween(head, 1, 5);
        Display(head);

    }
    public static void Display(Node head){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
    }
    public static void reverse(Node head){
        Node curr = head;
        Node fwd = null;
        Node prev = null;
        while(curr!=null){
            fwd = curr.next;
            curr.next = prev;
            prev = curr;
            curr = fwd;
        }
    }

    public static Node reverseBetween(Node head, int left, int right){
        if(head.next == null) return head;
        if(left == right) return head;

        Node dummy = new Node(-1);
        Node temp1 = dummy;
        Node temp2 = dummy;
        dummy.next = head;

        for(int i=1 ; i<left ; i++){
            temp1 = temp1.next;
        }
        Node head2 = temp1.next;
        Node tail1 = temp1;
        for(int i=1 ; i<=right ; i++){
            temp2 = temp2.next;
        }
        Node tail2 = temp2;
        Node head3 = tail2.next;

        tail1.next = null;
        tail2.next = null;

        reverse(head2);

        tail1.next = tail2;
        head2.next = head3;

        return dummy.next;
    }
}
