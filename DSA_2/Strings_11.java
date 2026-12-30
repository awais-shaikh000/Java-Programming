package DSA_2;

// REVERSE EACH WORD IN A GIVEN STRING
// import java.util.*;

public class Strings_11 {
    public static void main(String[] args){
        String s = "Awais is a boy";

        //StringBuilder sb = new StringBuilder();

        StringBuilder ans = new StringBuilder() ;

        int i=0;
        for(int j=0 ; j<=s.length() ; j++){
            if(j==s.length() || s.charAt(j) == ' '){
               
                String word = s.substring(i,j);
                StringBuilder sb = new StringBuilder(word);
                
                ans.append(sb.reverse());

                if(j<s.length()){
                    ans.append(' ');
                }
                i=j+1;
            }
            
        }
        System.out.println(ans.toString());



    }
}
