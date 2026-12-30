package DSA_4;

// REVERSE AN ARRRAY USING RECURSION

public class Recursion_12 {
    public static void main(String[] args){

        int arr[] = {1,2,3,4,5,6,7,8,9,10};

        reverse(arr, 0, arr.length-1);

        for(int i=0; i<arr.length ; i++){
            System.out.print(arr[i] + " ");
        }

    }

    public static void reverse(int[] arr, int low, int high){
        
        if(low>high) return;

        int temp = arr[low];
        arr[low] = arr[high];
        arr[high] = temp;
        reverse(arr, low+1, high-1);
    }
}