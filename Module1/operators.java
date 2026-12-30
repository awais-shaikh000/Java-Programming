package Module1;

import java.util.Scanner;
public class operators {
    int phy;
    int chem;
    int maths;
    double total ;
    double avg;

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter Physics marks");
        int phy = sc.nextInt();
        

        System.out.println("Enter Chemistry marks");
        int chem = sc.nextInt();

        System.out.println("Enter Maths marks");
        int maths = sc.nextInt();

        double total = phy + chem+ maths;
        System.out.println("Total :" + total);

        double avg = total/3;
        System.out.println("Average :" + avg);
        
        sc.close();
    }   
}