package leetcodes;

// countAndSay(1) = "1"
// countAndSay(2) = RLE of "1" = "11"
// countAndSay(3) = RLE of "11" = "21"
// countAndSay(4) = RLE of "21" = "1211"

public class Problem_38 {
    public static void main(String[] args) {
        int n = 4;
        String ans = CountAndSay(n);
        System.out.println(ans);
    }
    public static String CountAndSay(int n){
        if (n==1) return "1";
        String s = CountAndSay(n-1);
        String ans = "";
        int i=0;
        int j=0;        
        while(j<s.length()){
            int count = 0;
            while(j<s.length() && s.charAt(i) == s.charAt(j)){
                j++;
                count ++;                
            }
            ans = ans + count + s.charAt(i);
            i=j;            
        }
        return ans;
    }
}
