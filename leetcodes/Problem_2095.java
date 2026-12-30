package leetcodes;

public class Problem_2095 {
    public static void main(String[] args) {
        ListNode n1 = new ListNode(5);
        ListNode n2 = new ListNode(10);
        ListNode n3 = new ListNode(15);
        ListNode n4 = new ListNode(20);
        ListNode n5 = new ListNode(25);
        ListNode n6 = new ListNode(100);

        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;
        n5.next = n6;
        deleteMiddle(n1);
        
    }
    public static void deleteMiddle(ListNode head) {
        int count = 0;
        ListNode temp = head;
        while(temp != null){
            count++;
            temp = temp.next;
        }
        if (count == 1){
            System.out.println(head.val);
            return;
        } 
        int middle = (count/2) -1;
        temp = head;
        while (middle>0){
            temp = temp.next;
            middle--;
        }
        temp.next = temp.next.next;

        temp = head;
        while(temp!=null){
            System.err.print(temp.val + " ");
            temp = temp.next;
        }
    }
}
