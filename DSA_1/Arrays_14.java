package DSA_1;

// COPYING ARRAYS

public class Arrays_14 {

    public static void main(String[] args){
        
        int[] arr = {1,3,5,7,9,11};
        int[] arr2 = new int[arr.length];

        for (int i=0 ; i<arr.length ; i++){
            arr2[i] = arr[i]; 
        }

        for (int j=0 ; j<arr.length ; j++){
            System.out.print(arr2[j] + " "); 
        }
    }
}
