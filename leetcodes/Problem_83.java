package leetcodes;

class Node{
    Node next;
    int val;
    Node(int val){
        this.val = val;
    }
}

public class Problem_83{
    public static void main(String[] args) {
        Node n1 = new Node(1);
        Node n2 = new Node(1);
        Node n3 = new Node(2);
        Node n4 = new Node(2);
        Node n5 = new Node(2);

        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;
        n5.next = null;

        deleteDuplicates(n1);
        Node temp = n1;
        while (temp!=null){
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
    }

    public static Node deleteDuplicates(Node head) {
        Node temp1 = head;
        Node temp2 = head;
        while(temp2 != null){
            while(temp1.val != temp2.val){
            temp2 = temp2.next;
            }
            temp1.next = temp2;
        }
        return head;
    }

}