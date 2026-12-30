package leetcodes;

// class Node{
//     Node next;
//     int val;
//     Node(int val){
//         this.val = val;
//     }
// }
public class Problem_725 {
    public static void main(String[] args) {
        Node head = new Node(5);
        Node n2 = new Node(10);
        Node n3 = new Node(15);
        Node n4 = new Node(20);
        Node n5 = new Node(25);
        Node n6 = new Node(30);
        Node n7 = new Node(35);
        Node n8 = new Node(35);

        head.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;
        n5.next = n6;
        n6.next = n7;
        n7.next = n8;
        n8.next = null;

        int k = 3;

        Node[] ans = splitListToParts(head, k);
        for(int i=0 ; i<k ; i++){
            System.out.println(ans);
        }
    }

    public static Node[] splitListToParts(Node head, int k){

        Node[] ans = new Node[k];

        Node temp = head;
        int len = 0;
        while(temp!=null){
            temp = temp.next;
            len++;
        }

        int baseSize = len / k; // baseSize = 2
        int extraNodes = len % k; // extraNode = 2
        int idx = 0;
        int size = 0;
        temp = head;
        while(idx<k){
            if(extraNodes > 0){
                size = baseSize + 1;
                extraNodes--;
            }else{
                size = baseSize;
            }
            if(size == 0){
                ans[idx] = null;
                idx++;
                continue;
            }
            Node curr = temp;
            for(int i=1 ; i<size ; i++){
                temp = temp.next;
            }
            ans[idx] = curr;
            curr = temp.next;
            temp.next = null;
            temp = curr;
            idx++;           
        }
        return ans;
    }
}
