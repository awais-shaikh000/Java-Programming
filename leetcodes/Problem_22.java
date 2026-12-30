package leetcodes;

// RECURSION
// GENERATE PARENTHESIS

import java.util.*;

public class Problem_22 {
    public static void main(String[] args) {
        
        List<String> list = new ArrayList<>();
        String s = "";
        int n = 4;

        GenerateParenthesis(n, s, 0, 0, list);
        System.out.print(list);
    }

    public static void GenerateParenthesis(int n, String s, int left, int right, List<String> list){

        if(right == n){
            list.add(s);
            return;
        }
        if(left < n){
            GenerateParenthesis(n, s+"(", left+1, right, list);
        }
        if(right < left){
            GenerateParenthesis(n, s+")", left, right+1, list);
        }
    }
}
