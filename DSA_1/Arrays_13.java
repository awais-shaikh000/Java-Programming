package DSA_1;

//REMOVING DUPLICATES.

public class Arrays_13 {
    public static void main(String[] args) {
        
        int[] arr = {1,2,3,1,2,3,4,5,6,4};

        int count = 0;

        int[] unique = new int[arr.length];

        for(int i=0 ; i<arr.length ; i++){

            boolean found = false;

            for (int j=0 ; j<count ; j++){
                if (arr[i] == unique[j]){
                    found = true;
                    break;
                }
            }
            if (!found){
                unique[count] = arr[i];
                count++;

            }
        }
        System.out.println("After removing duplicates");

        for(int i=0 ; i<count ; i++){
            System.out.print(unique[i] + " ");
        }


    }
}
