package DSA_1;

// Delete an element in an array

public class Arrays_23 {
    public static void main(String[] args){
        int[] arr = {1,2,3,4,10,5,6,7,8,9};

        int pos = 4;

        System.out.println("Deleted element : " + arr[pos]);

        for(int i=pos ; i<arr.length-1 ; i++){
            arr[i] = arr[i+1];
        }

        for(int i=0 ; i<arr.length-1 ; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
