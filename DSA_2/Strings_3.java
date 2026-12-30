package DSA_2;

public class Strings_3 {

    public static int compareTo(String s1 , String s2){
        int n=0;
        if (s1.length() > s2.length()){
            n = s2.length();
        }else{
            n = s1.length();
        }
        
        for (int i=0 ; i<n ; i++){
            if(s1.charAt(i) != s2.charAt(i)){
                return s1.charAt(i)-s2.charAt(i);
            }
        }

        return s1.length()-s2.length();
    }
    public static void main(String[] args){

        String s1 = "qwerty";
        String s2 = "qwerti";

        int result = compareTo(s1,s2);
        System.out.println(result);
        System.out.println();

        System.out.println("Using inbuilt function");
        System.out.println(s1.compareTo(s2));

    }
}
