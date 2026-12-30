package Module2;
// Factorial
import java.util.Scanner;

public class forDemo2 {
    public static void main(String[] args){

         Scanner sc = new Scanner(System.in);

        int factorial = 1;
        System.out.println("Enter the number to find factorial");
        int fact = sc.nextInt();

        // for(int i=fact-1 ; i>=1 ; i--){
        //     fact = fact*i;
        // }

        for(int i=1 ; i<=fact ; i++){
            factorial = factorial * i;
        }

        System.out.println("Factorial is :" + factorial );
        sc.close();
    }
}
