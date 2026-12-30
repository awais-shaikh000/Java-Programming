package DSA_1;

//PRINT ALL SUB-ARRAYS

public class Arrays_29 {
    public static void main(String[] args){
        int[] arr = {1,2,3,4,5,6,7};

        for(int i=0 ; i<arr.length ; i++){
            System.out.println();
            for (int j=i ; j<arr.length ; j++){
                System.out.println();
                for(int k=i ; k<=j ; k++){
                    System.out.print(arr[k] + " ");
                }
            }
        }
    }
}
