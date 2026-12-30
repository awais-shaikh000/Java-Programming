package leetcodes;

class Node{
    Node next;
    Node random;
    int val;
    Node(int val){
        this.val = val;
    }
}

public class Problem_138 {
    public static void main(String[] args) {
        Node head = new Node(7);
        Node n2 = new Node(13);
        Node n3 = new Node(11);
        Node n4 = new Node(10);
        Node n5 = new Node(1);

        head.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;
        n5.next = null;

        head.random = n3;
        n2.random = n2;
        n3.random = n5;
        n4.random = n3;
        n5.random = head;

        head = copyRandomList(head);
        Node temp = head;
        while (temp!=null){
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
    }
    
    public static Node copyRandomList(Node head){

        Node temp = head;
        Node dummy = new Node(-1);
        Node t = dummy;

        while(temp!=null){
            Node newNode = new Node(temp.val);
            t.next = newNode;
            t = t.next;
            temp = temp.next;
        }

        Node temp1 = head;
        Node head2 = dummy.next;
        Node temp2 = head2;
        dummy.next = null;
        temp = dummy;

        while(temp2!=null){
            temp.next = temp1;
            temp1 = temp1.next;
            temp = temp.next;
            temp.next = temp2;
            temp2 = temp2.next;
            temp = temp.next;
        }
        temp1 = head;
        temp2 = head2;

        while(temp1 != null){
            if(temp1.random == null){
                temp2.random = null; 
            }else{
                temp2.random = temp1.random.next;
            }
            temp1 = temp1.next.next;
            temp2 = temp2.next.next;
        }

        temp1 = dummy;
        temp = head;
        Node dummy2 = new Node(-1);
        temp2 = dummy2;

        while(temp!=null){
            temp1.next = temp;
            temp1 = temp1.next;
            temp = temp.next;
            temp2.next = temp;
            temp2 = temp2.next;
            temp = temp.next;
        }
        temp1.next = null;
        return head2;
    }
}
