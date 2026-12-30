package DSA_1;

public class Arrays_5 {

   // Sum andd average in of an array
    public static void main(String[] args) {
        
        int sum = 0;
        double avg = 0 ;
        int[] arr = {5,10,15,20,25,30,35,40};

        for(int i = 0 ; i < arr.length ; i++){
            System.out.println(arr[i]);
        }
        
        for(int i = 0 ; i < arr.length ; i++){
            sum = sum + arr[i];
        }

        avg = (double)sum/ arr.length;

        System.out.println("Sum of array : " + sum);
        System.out.println("Average of array : " + avg);
    }
}
