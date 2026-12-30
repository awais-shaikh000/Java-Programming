// package DSA_8;

// class Node{
//     Node next;
//     int val;
//     Node(int val){
//         this.val = val;
//     }
// }

// class MyQueue{
//     Node head;
//     Node tail;
//     int size = 0;

//     void add(int val){
//         Node newNode = new Node(val);
//         if(tail == null){
//             head = tail = newNode;
//         }else{        
//             tail.next = newNode;
//             tail = newNode;
           
//         }
//         size++;
//     }

//     void remove(){
//         if(head == null){
//             System.out.println("Empty Queue ");
//         }else{
//             head = head.next;
//             size--;
//         }
//     }

//     void peek(){
//         if(head == null){
//             System.out.println("Invalid Index");
//         }else{
//             System.out.println(head.val);
//         }
//     }

//     void Display(){
//         Node temp = head;
//         while(temp!=null){
//             System.out.print(temp.val + " ");
//             temp = temp.next;
//         }
//         System.out.println();
//     }
// }

// public class Queues_3 {
//     public static void main(String[] args) {
//         MyQueue q = new MyQueue();
//         q.add(1);
//         q.add(2);   
//         q.add(3);
//         q.add(4);
//         q.add(5);
//         q.Display();

//         q.remove();
//         q.Display();

//         q.peek();

//         q.Display();

//     }
// }