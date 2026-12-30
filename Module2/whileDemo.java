package Module2;
// printing tables

import java.util.Scanner;

public class whileDemo {
    public static void main(String[] args){

        Scanner sc = new Scanner (System.in);

        System.out.println("Enter an number you want to print table of :");
        int num = sc.nextInt();
        int i=1;
        while(i<=10){
            System.out.println(num +" x " + i +" = " + ( i*num));
            i++;
        }   
        sc.close();
    }
}
