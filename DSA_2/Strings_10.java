package DSA_2;

// STRING COMPRESSION

public class Strings_10 {
    public static void main(String[] args){
        String s = "aaaabbcccdeee";

        String ans = "";

        int i=0;
        for (int j=0 ; j<=s.length() ; j++){

            if(j==s.length() || s.charAt(i) != s.charAt(j) ){
                int count = j-i;

                ans = ans+s.charAt(i)+count;
            
                i=j;
            }
        }
        System.out.println(ans);
        
    }
}
