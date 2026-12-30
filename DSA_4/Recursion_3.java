package DSA_4;

public class Recursion_3 {
    public static void main(String[] args) {
        int n = 4;
        int f = factorial(n);
        System.out.println("Factorial is : " + f);
    }
    public static int factorial(int n){     
        if(n==1 || n==0) return 1;    
        int fact = n * factorial(n-1);
        return fact;
    }
}
