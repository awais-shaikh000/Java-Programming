package leetcodes;

public class Problem_2058 {
    public static void main(String[] args) {
        Node head = new Node(5);
        Node n2 = new Node(3);
        Node n3 = new Node(1);
        Node n4 = new Node(2);
        Node n5 = new Node(5);
        Node n6 = new Node(1);
        Node n7 = new Node(2);

        head.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;
        n5.next = n6;
        n6.next = n7;
        n7.next = null;
        nodesBetweenCriticalPoints(head);


        
    }
    public static int[] nodesBetweenCriticalPoints(Node head){
        int[] ans = new int[2];

        if(head == null || head.next == null || head.next.next == null){
            return new int[]{-1, -1};
        }

        Node a = head;
        Node b = a.next;
        Node c = b.next;
        int idx = 1;
        int idxl = -1;
        int idxf = -1;
        int min;
        int minDist = Integer.MAX_VALUE;
        int maxDist = -1;


        while(c != null){
            if(b.val>a.val&&b.val>c.val || b.val<a.val&&b.val<c.val){
                if(idxf == -1) idxf = idx;
                if(idxl != -1){
                    min = idx - idxl;
                    if(min<minDist) minDist = min;
                }
                idxl = idx;
            }
            a=a.next;
            b=b.next;
            c=c.next;
            idx++;
        }
        maxDist = idxl - idxf;
        if(maxDist == 0) maxDist = -1;
        if(minDist == Integer.MAX_VALUE) minDist = -1;
        ans[0] = minDist;
        ans[1] = maxDist;
        return ans;
        
    }
}
    