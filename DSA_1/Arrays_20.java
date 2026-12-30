package DSA_1;

//LEFT ROTATION
// Challenge 🧩

// Write a program that:

// Creates an integer array with your own values.
// Performs a left rotation by 1 position.
// Do it without creating another array.
// Print the final array.

public class Arrays_20 {
    public static void main(String[] args){
        int[] arr = {1,2,3,4,5,6,7,8,9,10};

        int first = arr[0];

        for (int i=0 ; i<arr.length-1 ; i++){
            arr[i] = arr[i+1];
        }

        arr[arr.length-1] = first;

        for (int i=0 ; i<arr.length ; i++){
            System.out.print(arr[i] + " " );
        }
    }
}
