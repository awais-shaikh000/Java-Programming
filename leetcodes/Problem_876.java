package leetcodes;

class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}
public class Problem_876 {
    public static void main(String[] args) {
        ListNode n1 = new ListNode(5);
        ListNode n2 = new ListNode(10);
        ListNode n3 = new ListNode(15);
        ListNode n4 = new ListNode(20);
        ListNode n5 = new ListNode(25);

        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;
        n5.next = null;

        ListNode ans = middleNode(n1);
        System.out.println(ans.val);
    }

    public static ListNode middleNode(ListNode head) {

        // THIS IS SLOW-FAST APPROACH
        ListNode slow = head;
        ListNode fast = head;

        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;

        // THIS IS NORMAL APPROACH
        // ListNode temp = head;
        // int count = 1;
        // while(temp.next != null){
        //     temp=temp.next;
        //     count++;
        // }
        // int first = count/2;
        // temp = head;
        // while(first > 0){
        //     temp = temp.next;
        //     first--;
        // }
        // return temp;
        
    }
}
