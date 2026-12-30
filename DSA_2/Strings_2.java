package DSA_2;

//PALIINDROME STRING

public class Strings_2 {
// 1. TWO POINTER APPROACH
    public static void main(String[] args){
        String str = "MARKRAM";
        int st = 0;
        int end = str.length()-1;
        boolean pal = true;

        while(st<end){
            if(str.charAt(st) == str.charAt(end)){
                st++;
                end--;
            }else{
                pal = false;
                break;
            }
        }
        if(pal){
            System.out.println("Is a palindrome");
        }else if (!pal){
            System.out.println("Not a palindrome");
        }
    }
    
}

// 2. BRUTE FORCE APPROACH

//         String str = "MARKRAM";
//         System.out.println(str.length());
//         boolean pal = true;
//         for(int i=0 ; i<str.length()/2 ;i++){
//             for(int j=str.length()-1-i ; j>str.length()-i-1 ; j--){
//                 if (str.charAt(i) != str.charAt(j)){
//                     pal = false;
//                     break;
//                 }
//             }
//         }
//         if(pal){
//             System.out.println("Is a palindrome");
//         }else{
//             System.out.println("Not a palindrome");
//         }
//     }
// }