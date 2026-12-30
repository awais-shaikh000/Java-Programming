package DSA_1;

// RANGE SUM

import java.util.Scanner;
public class Arrays_32 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] arr = {1,2,3,4,5,6,7};
        int sum = 0;

        int prefix[] = new int[arr.length];
        prefix[0] = arr[0];

        for(int i=1 ; i<arr.length ; i++){
            prefix[i] = prefix[i-1] + arr[i];
        }

        System.out.println("Enter Starting index ");
        int left = sc.nextInt();
        System.out.println("Enter Ending index ");
        int right = sc.nextInt();

        if(left == 0){
            sum = prefix[right];
        }else{
            sum = prefix[right] - prefix[left-1];
        }

        System.out.println("Sum of the given range is :" + sum);
        sc.close();
    }
}
