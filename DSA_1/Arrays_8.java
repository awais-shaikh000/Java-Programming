package DSA_1;

import java.util.Scanner;

public class Arrays_8 {
    
    public static void main(String[] args) {
        int target;
        int index = -1;
        Scanner sc = new Scanner(System.in);
        
        int[] arr = {10,50,30,20,60,100};
        System.out.println("Given Array is : ");
        for (int i=0 ; i<arr.length ; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        System.out.println("Enter a target");
        target = sc.nextInt();

        for (int i=0 ; i<arr.length ; i++){
            if (arr[i]==target){
                index = i;
                break;
            }                      
        }
        if (index != -1){
            System.out.println("Target element found at index " + index );
        }else{
            System.out.println("Target element not found "  );
        }
        sc.close();
    }
}
