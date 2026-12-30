package DSA_4;

// a RAISED TO POWER b

public class Recursion_4 {
    public static void main(String[] args){
        int a = 3;
        int b = 4;
        
        int ans = power(a,b);
        System.out.println(ans);

    }

    // public static int power(int a, int b){
    //     if(b==0) return 1;
    //     int ans = a* power(a,b-1);
    //     return ans;
    // }

    public static int power(int a, int b){
        if(b==0) return 1;
        int call = power(a,b/2);

        if(b%2 == 0) return call*call;
        else return a*call*call;

    }
}
