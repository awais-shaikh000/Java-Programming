package DSA_7;

import java.util.Stack;
public class Stacks_2 {
    public static void main(String[] args) {

        Stack<Integer> st = new Stack<>();

        st.push(80);
        st.push(30);
        st.push(-2);
        st.push(40);
        st.push(10);

        Stack<Integer> st2 = new Stack<>();

        while(st.size()>0){
            int top = st.pop();
            System.out.print(top + " ");
            st2.push(top);
        }
        System.out.println();
        
        while(st2.size()>0){
            int top = st2.pop();
            System.out.print(top + " ");
            st.push(top);
        }

    }
}
