package leetcodes;
import java.util.*;
public class Problem_3 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String");
        String s = sc.nextLine();
        
        int i = 0;
        int j=0;
        int len, start=0, end=0, maxLen = 0;
        
        while (j<s.length()){
            boolean found = false;
            for(int k=i ; k<j ; k++){
                if (s.charAt(k) == s.charAt(j)){
                    found = true;
                    i = k+1;
                    break;
                }
            }
            if(!found){
                len = j-i+1;

                if(len > maxLen){
                    maxLen = len;
                    start = i;
                    end = j;
                }
                j++;
            }
            

        } 
        System.out.println("Length = " + maxLen);
        System.out.println(s.substring(start,end+1));
        sc.close();
    }
}
