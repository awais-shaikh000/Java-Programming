package DSA_2;

//BASICS AND REVERSE STRING-BUILDER.

public class Strings_6 {
    public static void main(String[] args){

        StringBuilder s = new StringBuilder(221);

        s.append("Awais");
        System.out.println(s);
        System.out.println("Capaity : " + s.capacity() + " and Length : " + s.length());

        int start = 0;
        int end = s.length()-1;

        while(start<end){
            char temp1 = s.charAt(start);
            char temp2 = s.charAt(end);

            s.setCharAt(start,temp2);
            s.setCharAt(end , temp1);
            start++;
            end--;
        }

        System.out.println(s);
    }
}