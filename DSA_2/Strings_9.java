package DSA_2;

// RETURN FIRST NON REPEATING CHARACTER

// import java.util.*;

public class Strings_9 {
    public static void main(String[] args){

        String s = "awais shaikh";

        char nonRep = s.charAt(0);
        int[] arr = new int[26];

        for(int i=0 ; i<s.length() ; i++){
            if(s.charAt(i) != ' ')
            arr[s.charAt(i)-97]++;
        }
        for(int i=0 ; i<s.length() ; i++){
            if (arr[s.charAt(i)-97] == 1){
                nonRep = s.charAt(i);
                break;
            }
        }
        System.out.println(nonRep);
        
    }
}

// 1. BRUTE FORCE 

//         String s = "a waisshaikh";
//         boolean unique = false;
//         char ans = ' ';

//         for(int i=0 ; i<s.length() ; i++){
//             boolean found = false;
//             for(int j=0 ; j<s.length() ; j++){
                
//                 if(s.charAt(i) == s.charAt(j) && i!=j ){
//                     found = true;
//                     break;
//                 }
//             }
//             if(!found && s.charAt(i)!=' '){
//                     unique=true;
//                     ans = s.charAt(i);
//                     break;
//                 }
//         }
//         if(unique){
//             System.out.println(ans);
//         }else{
//             System.out.println("Not found");
//         }