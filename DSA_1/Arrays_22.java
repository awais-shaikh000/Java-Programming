package DSA_1;

//Insertion in an array

public class Arrays_22 {
    public static void main(String[] args){
        int[] arr = {1,2,3,4,5,6,7,8};
        int[] newArr = new int[arr.length+1];

        int pos = 4;
        int val = 10;

        for(int i=0 ; i<arr.length ; i++){
            newArr[i] = arr[i];
        }

        for(int i=arr.length ; i>pos ; i--){
            newArr[i] = newArr[i-1];
        }
        newArr[pos] = val;

        for (int i=0 ; i<newArr.length ; i++){
            System.out.print(newArr[i] + " ");
        }
    }
}
