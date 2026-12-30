package DSA_2;

//Count number of vowels in a given string

public class Strings_1 {
    public static void main(String[] args){


        String str = "awais is a good boy";
        int count = 0;
        for(int i=0 ; i<str.length() ; i++){
            if(str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o' || str.charAt(i) == 'u'  ){
                count++;
            }
        }

        System.out.println("Number of vowels : " + count);

    }
    
    
}
