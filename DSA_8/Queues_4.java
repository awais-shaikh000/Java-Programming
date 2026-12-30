package DSA_8;

class MyQueue{
    int arr[];
    int size;
    int front;
    int rear;

    MyQueue(int capacity){
        arr = new int[capacity];
    }
    
    void add(int val){
        if(size == arr.length){ 
            System.out.println("Queue is FULL");
            return;
        }  
        arr[rear] = val;
        rear++;
        if(rear == arr.length) rear = 0;
        size++;
    }

    void remove(){
        if(size == 0)System.out.println("Queue is EMPTY");
        front++;
        if(front == arr.length)front =0;
        size--;
    }

    void peek(){
        if(size == 0){
            System.out.println("Queue is EMPTY");
        }else{
            System.out.println(arr[front]);
        }    
    }

    void Display(){
        if(size == 0) System.out.println("Queue is EMPTY");

        if(front >= rear){
            int end = arr.length;
            for(int i=front ; i<end ; i++){
                System.out.print(arr[i] + " ");
            }
            for(int i=0 ; i<rear ; i++){
                System.out.print(arr[i] + " ");
            }
        }else{
            for(int i=front ; i<rear ; i++){
                System.out.print(arr[i] + " ");
            }
        }
        System.out.println();
    }
}

public class Queues_4 {
    public static void main(String[] args) {
        MyQueue q = new MyQueue(4);
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.Display();

        q.remove();
        q.Display();

        q.add(100);
        q.Display();

        q.peek();
    }

}
