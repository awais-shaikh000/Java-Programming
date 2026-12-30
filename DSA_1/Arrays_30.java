package DSA_1;

//KADANE'S ALGORITHM (Sum of Maximum Subarray)

public class Arrays_30 {
    public static void main(String[] args){

        int[] arr = {-1,-2,-3,-4,-5,-6,-7};
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;

        for(int i=0 ; i<arr.length ; i++){

            currSum = currSum + arr[i];

            if(currSum > maxSum){
                maxSum = currSum;
            } 

            if (currSum < 0){
                currSum = 0;
            }
        }
            System.out.println(maxSum);     
    }
}

//BRUTE FORCE APPROACH

//         int[] arr = {1,-2,3,-4,5};
//         int currMax = 0;
//         int maxSum = 0;
        
//         for(int i=0 ; i<arr.length ; i++){
//             currMax = 0;
//             for (int j=i ; j<arr.length ; j++){                     
//                 currMax = currMax + arr[j]; 

//                 if (currMax > maxSum) {
//                 maxSum = currMax;
//                 }
//             }        
//         }
//         System.out.println(maxSum);