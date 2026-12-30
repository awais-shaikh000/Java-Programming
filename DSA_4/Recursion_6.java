package DSA_4;

public class Recursion_6 {
    public static void main(String[] args) {
        int num = 5;
        
        int ans = findSum(num);
        System.out.println(ans);
    }
    public static int findSum(int n){
        if(n==0) return 0;
        
        
        int ans = n + findSum(n-1);
        return ans;
    }
}
