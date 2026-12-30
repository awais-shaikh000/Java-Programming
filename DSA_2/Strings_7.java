package DSA_2;

// ANAGRAMS

import java.util.*;

public class Strings_7 {
    public static void main(String[] args){
        String s1 = "anagram";
        String s2 = "nagaram";

        if(s1.length() != s2.length()){
            System.out.println("Not an anagram");
        }else{

            boolean ana = true;

            char[] arr1 = s1.toCharArray();
            char[] arr2 = s2.toCharArray();

            Arrays.sort(arr1);
            Arrays.sort(arr2);

            for(int i=0 ; i<arr1.length ; i++){
                if(arr1[i] != arr2[i]){
                    ana = false;
                    break;
                }
            }
            if(ana){
                System.out.println("Is an anagram");
            }else{
                System.out.println("Not an anagram");
            }
            
        }
    }
}
