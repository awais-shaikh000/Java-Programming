package leetcodes;
// class Node{
//     Node next;
//     int val;
//     Node(int val){
//         this.val = val;
//     }
// }
public class Problem_234 {
    public static void main(String[] args) {
        Node head = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(2);
        Node n4 = new Node(3);

        head.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = null;

        Node slow = head;
        Node fast = head;

        while(fast.next!=null && fast.next.next!=null){
            slow = slow.next;
            fast = fast.next;
        }
        Node head2 = slow.next;
        head2 = reverse(head2);
        Node temp = head;
        Node temp1 = head2;
        while(temp1!=null){
            if(temp.val != temp1.val) {
                System.out.println("false");
                break;
            }    
            temp = temp.next;
            temp1 = temp1.next;
        }
        if(temp1 == null){
            System.out.println("true");
        }
        

    }

    public static Node reverse(Node head){
        Node curr = head;
        Node prev = null;
        Node fwd = null;
        while(curr!=null){
            fwd = curr.next;
            curr.next = prev;
            prev = curr;
            curr = fwd;
        }
        return prev;
    }
}
