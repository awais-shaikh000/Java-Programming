package DSA_1;

//DUPLICATES...

public class Arrays_12 {
    public static void main(String[] args) {


        int[] arr = {1,1, 1, 2, 2};

        for(int i=0 ; i<arr.length ; i++){
            boolean found = false;
            for(int j=0 ; j<i ; j++){
                if(arr[i] == arr[j]){
                    found = true;
                    break;
                }
            }

            if (found){
                continue;
            }    

            for (int k=i+1 ; k<arr.length ; k++){
                if(arr[i] == arr[k]){
                System.out.println("Duplicate : " + arr[i]);
                break;    
                }
            }
        }
    }
}

