package DSA_1;

// TRAVERSING IN ARRAY 

public class Arrays_3 {
    
    public static void main(String[] args) {
        int[] marks = {85 , 98 , 78, 92 , 88 , 95 , 80};
        for (int i=0 ; i<marks.length ; i++){
            System.out.println("index : " + i + " = " + marks[i]);
        }

        for( int num : marks){
            System.out.println(num);
        }

        System.out.println("Array Length = " + marks.length);
    }
}

