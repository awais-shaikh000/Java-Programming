package DSA_1;

//Reverse of an array

public class Arrays_9 {

    public static void main(String[] args){

        int arr[] = {10,12,14,16,18,20,22,24,26,28,30};
        int left = 0;
        int right = arr.length-1;

        System.out.println("Original array :");
        for(int i = 0 ; i<arr.length ; i++){
            System.out.print(arr[i] + " ");
        }

        for(int i = 0 ; i<(arr.length)/2 ; i++){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        System.out.println();
        System.out.println("Reversed array :");
        for(int i = 0 ; i<arr.length ; i++){
            System.out.print(arr[i] + " ");
        }



    }
    
}
