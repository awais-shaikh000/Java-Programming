package DSA_8;

import java.util.LinkedList;
import java.util.Queue;

// ADD, REMOVE AND PEEK AT ANY INDEX

public class Queues_2 {
    public static void main(String[] args) {

        Queue<Integer> q = new LinkedList<>();

        q.add(10); 
        q.add(20); 
        q.add(30); 
        q.add(40); 
        q.add(50); 
        System.out.println(q);

        // ADD 60 AT INDEX 3;

        addAtIndex(60, 2, q);
        System.out.println(q);

        removeAtIndex(4, q);
        System.out.println(q);

        peekAtIndex(3, q);
        System.out.println(q);

    }
    public static void  addAtIndex(int val, int idx, Queue<Integer> q){
        int n = q.size();
        for(int i=0 ; i<idx ; i++){
            int a = q.remove();
            q.add(a);
        }
        q.add(val);

        for(int i=0 ; i<n-idx ; i++){
            int a = q.remove();
            q.add(a);
        }
    }

    public static void removeAtIndex(int idx, Queue<Integer> q){
        for(int i=0 ; i<idx ; i++){
            q.add(q.remove());
        }
        q.remove();
        for(int i=0 ; i<q.size()-idx ; i++){
            q.add(q.remove());
        }
    }

    public static void peekAtIndex(int idx, Queue<Integer> q){
        for(int i=0 ; i<idx ; i++){
            q.add(q.remove());
        }
        System.out.println(q.peek());
        for(int i=0 ; i<q.size()-idx ; i++){
            q.add(q.remove());
        }
    }
}