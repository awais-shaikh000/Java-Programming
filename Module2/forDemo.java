package Module2;
// Print even no.s from 2 to n

import java.util.Scanner;

public class forDemo {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);  
        System.out.println("Enter last number");
        int n = sc.nextInt();
        for(int i=2 ; i<=n ; i+=2 ){
            System.out.println(i);
        }
        sc.close();
    }
}
