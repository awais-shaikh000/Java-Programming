package DSA_4;

public class Recursion_5 {
    public static void main(String[] args){
        int num = 1234;
        int rev = 0;
        int ans = reverse(num, rev);

        System.out.println(ans);
    }

    public static int reverse(int n, int rev){
        if(n==0) {
            return rev;
        }
        

        int lastDig = n%10;
        rev = rev*10 + lastDig;
        n=n/10;
        int ans = reverse(n, rev);
        return ans;
        
    }




}
