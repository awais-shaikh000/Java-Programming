package Module2;
//print no.s from start to end given
import java.util.Scanner;

public class doWhileDemo {
    public static void main(String[] args){

        Scanner sc =new Scanner(System.in);

        System.out.println("Enter Starting number");
        int s = sc.nextInt();
        System.out.println("Enter Ending number");
        int e = sc.nextInt();
        System.out.println("The numbers are");
        do{
            System.out.println(s);
            s++;
        }while(s<=e);
        sc.close();
    }
}
