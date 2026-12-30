package DSA_2;
// Q.] MOST REPEATING CHARACTER

//import java.util.*; // WILL BE USED FOR SLIDING WINDOW APPROACH.
public class Strings_8 {

    public static void main(String[] args){
        // 3. FREQUENCY CHARACTER
        String s = "awais shaikh";
        int maxCount = 0;
        char maxFreq = s.charAt(0);

        int[] arr = new int[26];
        
        for(int i=0 ; i<s.length() ; i++){
            if(s.charAt(i) != ' ')
            arr[s.charAt(i)-'a']++;
        }

        for(int i=0 ; i<arr.length ; i++){

            if(arr[i] > maxCount){
                maxCount = arr[i];
                maxFreq = (char) (i + 'a');
            }
        }
        System.out.println(maxCount);
        System.out.println(maxFreq);
    }

}

//     1. BRUTE FORCE APPROACH

//         String s = "awais shaikhs";
//         int maxCount = 0;
//         char maxFreq = s.charAt(0);
        
//         for(int i=0 ; i<s.length() ; i++){
//             int count = 1;
//             for(int j=i+1 ; j<s.length() ; j++){
//                 if(s.charAt(i) == s.charAt(j)){
//                     count++;
//                 }        
//             }
//                 if (count>maxCount){
//                     maxCount = count;
//                     maxFreq = s.charAt(i);
//                 }else if(count == maxCount && maxFreq<s.charAt(i)){
//                     maxFreq = s.charAt(i);
//                 }         
//         }
//         System.out.println(maxCount);
//         System.out.println(maxFreq);


//      2. SLIDING WINDOW APPROACH
//         String s = "awais shaikh";
//         int maxCount = 0;
//         char maxFreq = s.charAt(0);
//         char[] arr = s.toCharArray();
//         Arrays.sort(arr);
//         s= new String(arr);
//         System.out.println(s);
        
//         int i=0;
//         for(int j=0 ; j<s.length() ; j++){
            
//             if(s.charAt(i) != s.charAt(j)){
//                 int count = j-i;
            
//                 if(count>maxCount){
//                     maxCount = count;
//                     maxFreq = s.charAt(i);
//                 }
//                 i=j;
//             }
                      
//         }
//         System.out.println(maxCount);
//         System.out.println(maxFreq);