package DSA_6;
class ListNode{
    ListNode next;
    ListNode prev;
    int val;
    ListNode(int val){
        this.val = val;
    }
}

class DoublyLL{
    ListNode head;
    ListNode tail;
    int size = 0;

    void addAtHead(int val){        
        ListNode temp = new ListNode(val);
        if(head == null){
            head = tail = temp;
        }else{
            temp.next = head;
            head.prev = temp;
            head = temp;
        } 
        size++;       
    }

    void addAtTail(int val){
        if(tail == null){
            addAtHead(val);
        } 
        else{
            ListNode temp = new ListNode(val);
            temp.prev = tail;
            tail.next = temp;
            tail = temp;
        }
        size++;
    }

    void deleteAtHead(){
        if(size == 0) {
            System.out.println("List is empty");
            return;
        }
        if(size == 1) {
            head = tail = null;
            return;
        }else{
            head = head.next;
            head.prev = null;
        }
        size--;
    }

    void insertAtIndex(int idx, int val){
        if(idx<0 || idx>size){
            System.out.println("Invalid Index");
            return;
        }
        if(idx == size){
            addAtTail(val);
        }else if(idx == 0){
            addAtHead(val);
        }else{
            ListNode newNode = new ListNode(val);
            ListNode temp = head;
            for(int i=1 ; i<=idx-1 ; i++){
                temp = temp.next;
            }
            ListNode b = temp.next;
            temp.next = newNode;
            newNode.prev = temp;
            newNode.next = b;
            b.prev = newNode;
            size++;
        }
        
    }

    void deleteAtIndex(int idx){

        if(idx<0 || idx>=size){
            System.out.println("Invalid Index");
            return;
        }
        if(idx == size-1){
            deleteAtTail();
        }else if(idx == 0){
            deleteAtHead();
        }else{
            ListNode temp = head;
            for(int i=1 ; i<idx ; i++){
                temp = temp.next;
            }
            ListNode b = temp.next.next;
            temp.next = b;
            b.prev = temp;
            size--;
        }
        
    }
    void deleteAtTail(){
        if(tail==null) {
            head = tail = null;
            return;
        }
        if(size == 1) {
            head = tail = null;
            return;
        }else{
            tail = tail.prev;
            tail.next = null;
        }
        size--;
    }

    void Display(){
        ListNode temp = head;
        while(temp!=null){
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}
public class Linked_List_3 {
    public static void main(String[] args) {
        DoublyLL dll = new DoublyLL();
        dll.addAtHead(5);
        dll.Display();

        dll.addAtTail(10);
        dll.addAtTail(15);
        dll.addAtTail(20);
        dll.addAtTail(25);
        dll.Display();

        dll.deleteAtHead();
        dll.Display();

        dll.deleteAtTail();
        dll.Display();

        dll.insertAtIndex(2, 100);
        dll.Display();

        dll.deleteAtIndex(3);
        dll.Display();

        System.out.println("size : " + dll.size);

    }
}