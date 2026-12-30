package DSA_1;

//RANGE ELEMENTS SUM

public class Arrays_34 {
    public static void main(String[] args){
        int[] arr = {1,2,3,4,5,6,7,8,9};
        int target =7;

        int left = 0;
        int right = arr.length-1;

        while(left<right){     
            if ((arr[left] + arr[right]) == target){
                System.out.println(arr[left] + " + " + arr[right] + " = " + target );
                left++;
                right--;
                
            }else if((arr[left] + arr[right]) < target){
                left++;
            }else if((arr[left] + arr[right]) > target){
                right--;
            }
        }

    }
}
