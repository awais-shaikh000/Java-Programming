package DSA_1;

// Smallest and Largest in an array

public class Arrays_6 {

    public static void main(String[] args){
        int[] arr = {-10,20,-30,40,-50,60,-70,80,-90,100};
        int largest = arr[0];
        int smallest = arr[0];
        int i;

        for (i = 0 ; i < arr.length ; i++){
            System.out.println(arr[i]);
        }

        for (i = 0 ; i < (arr.length) ; i++){
            if(largest < arr[i]){
                largest = arr[i];
            }
        }

        for(i=0 ; i<(arr.length); i++){
            if (smallest > arr[i]){
                smallest = arr[i];
            }
        }

        System.out.println("Largest number : " + largest);
        System.out.println("Smallest number : " + smallest);
    }
}
