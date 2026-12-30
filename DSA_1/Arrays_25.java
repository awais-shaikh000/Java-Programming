// package DSA_1;

//COMMON OF 2 ARRAYS (INTERSECTION)

//MY CODE
// public class Arrays_25 {
//     public static void main(String[] args){

//         int[] arr1 = {1, 2, 3, 4, 5};
//         int[] arr2 = {3, 4, 5, 6, 7};
//         int[] common = new int[arr1.length];
//         int counter =0;
//         int k=0;
//         for(int i=0 ; i<arr1.length ; i++){
//             for(int j=0 ; j<i ; j++){
//                 if (arr2[j] == arr1[i]){
//                     counter++;
//                     common[k] = arr2[j];
//                     k++;
//                 }
//             }
//         }

//         for(int i=0 ; i<k ; i++){
//             System.out.print(common[i] + " ");
//         }
//         System.out.println();
//         System.out.println("No. of common elements : " + counter);
//     }
// }


//CHAT GPT CODE

package DSA_1;

public class Arrays_25 {
    public static void main(String[] args){
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {3, 4, 5, 6, 7, 8, 2};

        for(int i = 0; i < arr1.length; i++) {

            for(int j = 0; j < arr2.length; j++) {

                if(arr1[i] == arr2[j]) {
                    System.out.print(arr1[i] + " ");
                    break;
                }
            }
        }
    }
}


