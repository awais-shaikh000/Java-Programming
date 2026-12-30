package DSA_4;

public class Recursion_7 {
    public static void main(String[] args){
        int a= 6;
        int b = 7;

        // int gcd = 0;
        // for(int i=1 ; i<a/2 ; i++){
        //     if(a%i == 0 && b%i==0){
        //         gcd = i;
        //     }
        // }
        // System.out.println(gcd);

        int ans = gcd(a,b);
        System.out.println(ans);

        
    }
    public static int gcd(int a, int b){
        if(b%a == 0) return a;

        return gcd(b%a, a);
    }
}
