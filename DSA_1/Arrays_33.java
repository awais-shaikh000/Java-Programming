package DSA_1;

//SLIDING WINDOW BASICS

public class Arrays_33 {
    public static void main(String[] args){
        int[] arr = {1,2,3,4,5,6,7};
        int k=4;
        int windowSum = 0;
        int maxSum = 0;

        for (int i=0 ; i<k ; i++){
            windowSum = windowSum + arr[i];

            maxSum = windowSum;
        }

        for(int i=k ; i<arr.length ; i++){
            windowSum = windowSum + arr[i] - arr[i-k];

            if(windowSum > maxSum){
                maxSum = windowSum;
            }
        }
        System.out.println("the max sum of range 4 subarray is : " + maxSum);
    }
}
