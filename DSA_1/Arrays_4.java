package DSA_1;

// SUM OF NUMBERS IN ARRAY

public class Arrays_4 {

    public static void main (String[] args){
        
        int[] arr = {1,2,3,4,5,6,7,8,9,10};

        for(int i = 0 ; i < arr.length ; i++ ){
            System.out.println(arr[i]);
        }
        int sum = 0;
        for(int i = 0 ; i < arr.length ; i++ ){
            sum = sum + arr[i];
        }

        System.out.println("The sum of array is : " + sum);
    }
}
