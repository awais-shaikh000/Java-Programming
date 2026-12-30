package DSA_1;

//MY CODE (NOT OPTIMIZED)

public class Arrays_28 {
    public static void main(String[] args){
        int[] arr = {7, 1, 5, 3, 6, 4};
        int maxDiff = 0;

        for(int i=0 ; i<arr.length ; i++){
            for (int j=0 ; j<i ; j++){
                int diff = arr[i] - arr[j];
                if (diff > maxDiff){
                    maxDiff = diff;
                }
            }
        }

        System.out.println("Maximum Difference is : " + maxDiff);
    }
}


// CHAT GPT CODE (OPTIMIZED):
// int[] arr = {7, 1, 5, 3, 6, 4};

// int min = arr[0];
// int maxDiff = 0;

// for(int i = 1; i < arr.length; i++) {

//     int diff = arr[i] - min;

//     if(diff > maxDiff) {
//         maxDiff = diff;
//     }

//     if(arr[i] < min) {
//         min = arr[i];
//     }
// }

// System.out.println("Maximum difference : " + maxDiff);
