package DSA_1;

//FREQUENCY

import java.util.Scanner;
public class Arrays_10 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int[] arr ={2,4,6,8,2,1,3,5,2,1,7,2};

        for(int i=0 ; i<arr.length ; i++){
            System.out.print(arr[i] + " ");
        }

        System.out.println();
        System.out.println("Enter target value :");
        int target = sc.nextInt();
        int frequency = 0;

        for(int i=0 ; i<arr.length ; i++){
            if (arr[i] == target){
                frequency++;
            }
        }
        if (frequency != 0){
            System.out.println("Frequency = " + frequency);
        }else{
            System.out.println("Target not found once");
        }
        sc.close();
    }
    

}
