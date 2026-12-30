package DSA_4;

// POWER SET
// You are given a string. You need to return the power set (in any order) of the string.

import java.util.*;

public class Recursion_13 {
    
    public static void main(String[] args) {
        String s = "abc";
        String ans = "";

        List<String> list = new ArrayList<>();

        PowerSet(ans, s, 0, list);
        Collections.sort(list);
        System.out.print(list);
    }

    public static void PowerSet(String ans, String s, int idx, List <String> list){

        if(idx == s.length()){
            list.add (ans + " ");
            return;
        }

        char ch = s.charAt(idx);
        PowerSet(ans+ch, s, idx+1, list); // Pick
        PowerSet(ans, s, idx+1, list); // Skip

    }
    

}
