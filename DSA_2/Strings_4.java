package DSA_2;

public class Strings_4{

    public static void main(String[] args){
        String s = "gopi";

        for(int i=0 ; i<s.length() ; i++){
            System.out.println();
            for(int j=i ; j<s.length() ; j++){
                System.out.print(s.substring(i,j+1) + " ");
            }
        }

        // for(int i=0 ; i<s.length() ; i++){
        //     System.out.println();
        //     for(int j=i ; j<s.length() ; j++){
        //         System.out.println();
        //         for(int k=i ; k<=j ; k++){
        //             System.out.print(s.charAt(k));                    
        //         }
        //     }
        // }
    }
}