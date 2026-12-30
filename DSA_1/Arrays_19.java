package DSA_1;

//Shift Zeros to the end

public class Arrays_19 {
    public static void main (String[] args){
        int[] arr = {1,0,2,0,3,0,4,0,5,0,6};

        int position = 0;

        for (int i=0 ; i<arr.length ; i++){
            if (arr[i] != 0){
                arr[position] = arr[i];
                position++;
            }
        }
        
        while(position < arr.length){
            arr[position] = 0;
            position++;
        }

        for (int i=0 ; i<position ; i++){
        System.out.print(arr[i] + " ");
        }
    }
}