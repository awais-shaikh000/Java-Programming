package DSA_1;

//ARRAYS SAME OR DIFFERENT

public class Arrays_15 {
    public static void main(String[] args){

        int[] arr = {1,2,3,4,5,6};
        int[] arr2 = {1,2,3,4,5,6};
        boolean equal = true;
        if (arr.length != arr2.length){
            equal = false;
        }else{
            for (int i=0 ; i<arr.length ; i++){
                if (arr[i] != arr2[i]){
                    equal = false;
                }
            }
        }
        if(equal){
            System.out.println("Arrays are same");
        }else{
            System.out.println("Arrays are not same");
        }
    }
}
