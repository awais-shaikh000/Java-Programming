package DSA_4;

// PRINT FROM 1 TO n

public class Recursion_2 {
    // static int n; // USING GLOBAL VARIABLE
    // public static void main(String[] args) {
    //     n=10;
    //     print(1);
    // }

    // public static void print(int x){
    //     if (x>n) return;
    //     System.out.print(x + " ");
    //     print(x+1);
    // }

    public static void main(String[] args) {
        int n = 10;
        int x = 1;
        print(x,n);
    }

    public static void print(int x, int n){
        if (x>n) return;
        System.out.print(x + " ");
        print(x+1, n);
    }
}
