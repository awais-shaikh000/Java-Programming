package DSA_7;

import java.util.Stack;

// STACKS BASICS

public class Stacks_1 {
    public static void main(String[] args) {

        Stack<Integer> st = new Stack<>();

        System.out.println("Empty : " + st.isEmpty());
        System.out.println("Size : "+st.size() );

        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        System.out.println(st);

        System.out.println(st.peek());

        st.pop();
        System.out.println(st);

        System.out.println("Empty : "+st.isEmpty());
        System.out.println("Size : " + st.size());
    }
}