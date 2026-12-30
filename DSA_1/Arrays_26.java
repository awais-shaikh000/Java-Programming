package DSA_1;

//UNION OF TWO ARRAYS

public class Arrays_26 {
    public static void main(String[] args){
        int[] arr1 = {1,2,3,4,5};
        int[] arr2 = {3,4,5,6,7,8,9};
        int union[] = new int[arr1.length + arr2.length];
        int k=0;

        for (int i=0 ; i<arr1.length ; i++){
            boolean found = false;
            for(int j=0 ; j<k ; j++){
                if(arr1[i] == union[j]){
                    found = true;
                    break;
                }
            }
            if (!found){
                union[k] = arr1[i];
                k++;
            }
        }

        for (int i=0 ; i<arr2.length ; i++){
            boolean found = false;
            for(int j=0 ; j<k ; j++){
                if(arr2[i] == union[j]){
                    found = true;
                    break;
                }    
            }
            if (!found){
                union[k] = arr2[i];
                k++;
            }
        }
        for (int i=0 ; i<k ; i++){
            System.out.print(union[i] + " ");
        }
        
    }
}
