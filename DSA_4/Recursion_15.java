package DSA_4;

// TOWER OF HANOI

public class Recursion_15 {
    public static void main(String[] args) {
        
        int n = 3;
        Hanoi(n, 'A', 'B', 'C');

    }

    public static void Hanoi(int n, char a, char b, char c){
        if(n==0) return;

        Hanoi(n-1, a, c, b); // Transfer n-1 disks from 'a' to 'b' via 'c'
        System.out.println(a+" -> "+c); // Transfer the nth disk from 'a' to 'c'
        Hanoi(n-1, b, a, c); // Transfer n-1 disks from 'b' to 'c' via 'a'
    }

}