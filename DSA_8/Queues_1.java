package DSA_8;

import java.util.*;
public class Queues_1 {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();

        q.add(10); 
        q.add(20); 
        q.add(30); 
        q.add(40); 
        q.add(50); 
        System.out.println(q);

        q.remove();
        System.out.println(q);

        for(int i=0 ; i<q.size() ; i++){
            int a = q.remove();
            System.out.print(a + " ");
            q.add(a);
        }
    }
}
