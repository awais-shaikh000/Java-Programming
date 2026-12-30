package DSA_1;

//Number of EVEN,ODD and ZEROS

public class Arrays_17 {
    public static void main(String[] args){
        int[] arr = {1,-2,3,0,-4,5,-6,0};
        int posCount = 0;
        int negCount = 0;
        int zeroCount = 0;

        for (int i=0 ; i<arr.length ; i++){
            if (arr[i] == 0){
                zeroCount++;
            }else if(arr[i] > 0){
                posCount++;
            }else if(arr[i] < 0){
                negCount++;
            }
        }
        System.out.println("Positive numbers : "+ posCount);
        System.out.println("Negative numbers : "+ negCount);
        System.out.println("zero numbers : "+ zeroCount);
    }
}
