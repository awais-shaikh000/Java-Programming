package DSA_6;
import java.util.*;
class Node{
    Node next;
    int val;
    Node(int val){
        this.val = val;
    }
}

class Linkedlist{
    Node head;
    Node tail;
    int size = 0;

    void insertAtHead(int val){
        Node temp = new Node(val);
        if(head == null){
            head = tail = temp;
        }else{
            temp.next = head;
            head = temp;
        }
        size++;
    }

    void insertAtTail(int val){
        Node temp = new Node(val);
        if(tail == null){
            head = tail = temp;
        }else{
            tail.next = temp;
            tail = temp;
        }
        size++;
    }

    void deleteAtHead(){
        if(head == null){
            System.out.println("Empty Linked list");
        }else{
            head = head.next;
        }
        if(head == null)
            tail = null;
        size--;
    }

    void deleteAtTail(){
        while(head != tail){

        }
    }

    boolean search(int val){
        if (head == null) 
            return false;
        Node temp = head;
        while(temp != null){
            if(temp.val == val){
                return true;
            }else{
                temp = temp.next;
            }
        }
        return false;
    }

    void insertInBetween(int idx, int val){
        Node temp = new Node(val);
        Node t = head;
        if(head == null){
            head = tail = temp;
        }else if(idx == size){
            insertAtTail(val);
        }else if(idx == 0){
            insertAtHead(val);
        }else if(idx>size || idx<0){
            System.out.println("Cannot perform insertion");
        }else{
            for(int i=1 ; i<idx ; i++){
                t = t.next;
            }
            temp.next = t.next;
            t.next = temp;
            size++;
        }
    }

    void DeleteFromBetween(int idx) {
        if(head == null){
            System.out.println("Empty Linked List");
        }else if(idx<0 || idx>=size){
            System.out.println("Invalid Index");            
        }else{
            Node temp = head;
            for(int i=1 ; i<idx ; i++){
                temp = temp.next;
                }
            temp.next = temp.next.next;
            size--;
            if(idx == size-1) tail = temp;
        }
    }

    void Display(){
        if(head == null) 
            return;
        Node temp = head;
        while(temp != null){
            System.out.print(temp.val +" ");
            temp = temp.next;
        }
        System.out.println();
    }

}
public class Linked_List_2{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        Linkedlist ll = new Linkedlist();
        ll.insertAtTail(10);
        ll.insertAtTail(20);
        ll.insertAtTail(30);
        ll.insertAtTail(40);
        ll.insertAtTail(50);
        ll.Display();

        ll.deleteAtHead();
        ll.Display();

        ll.insertAtHead(60);
        ll.Display();

        // ll.deleteAtTail();
        // ll.Display();

        System.out.println("Enter value and index of the element to be inserted");
        int idx = sc.nextInt();
        int val = sc.nextInt();
        ll.insertInBetween(idx, val);
        ll.Display();

        System.out.println("Enter index of the element to be Deleted");
        idx = sc.nextInt();
        ll.DeleteFromBetween(idx);
        ll.Display();

        int size = ll.size;
        System.out.println("Length of Linked List : " + size);

        System.out.println("Enter element to search");
        int search = sc.nextInt();
        System.out.println(search + " exists : " + ll.search(search));

        sc.close();
    }

}
