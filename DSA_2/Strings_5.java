package DSA_2;

//SUM OF ALL POSSIBLE SUBSTRINGS

public class Strings_5 {

    public static void main(String[] args){
    
        String s = "12345";
        int sum = 0;
        // int n = Integer.parseInt(s);

        for(int i=0 ; i<s.length() ; i++){
            System.out.println();
            for(int j=i ; j<s.length() ; j++){
                String substr = s.substring(i,j+1);
                System.out.println(substr);
                sum = sum + Integer.parseInt(substr);
                
            }
        }
         System.out.println(sum);
    }

}
