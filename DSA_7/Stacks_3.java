package DSA_7;

// PEEK, POP, PUSH AT ANY POSITION

import java.util.Stack;

public class Stacks_3 {
    public static void main(String[] args) {
        Stack <Integer> st = new Stack<>();

    // REMOVE POSITION 2 
    // INSERT 100 AT 3

        st.push(80); // 0 BOTTOM 
        st.push(30); // 1
        st.push(-2); // 2
        st.push(40); // 3
        st.push(10); // 4 TOP

        Stack<Integer> st2 = new Stack<>();

        int idx = 2;

        while(st.size() > idx+1){
            st2.push(st.pop());

        }
        int ele = st.pop();
        System.out.println("element popped : "+ ele);

        while(st2.size() > 0){
            st.push(st2.pop());
        }

        System.out.print(st);
        System.out.println();

        idx = 3;
        int val = 100;
        while(st.size()>idx){
            st2.push(st.pop());
        }
        st.push(val);
        while(st2.size() > 0){
            st.push(st2.pop());
        }
        
        System.out.println(st);

    }
}
