package Module3;

import java.util.Scanner;

public class methodRev_5 {

    static int calculate(int a , int b){
        return (a+b);
    }

    static double calculate (double a , double b){
        return (a*b);
    }

    static int calculate (int a){
        return (a*a);
    }

    static int calculate (int a, int b, String op){
        if (op.equals("max")){
            if (a>b){
                return a;
            }else{
                return b;
            }
        }else if (op.equals( "min")){
            if (a<b){
                return a;
            }else{
                return b;
            }
        }else {
            return 0;
        }

        
      

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a = 5;
        int b = 10;
        double c = 5.0;
        double d = 10.0;
        int sum,sq;
        double prod;

        sum = calculate(a,b);
        System.out.println("The addition is " + sum);

        prod = calculate( c , d);
        System.out.println("The multiplication is " + prod);

        sq = calculate(a);
        System.out.println("The Square is " + sq);

        System.out.println("Enter max or min (number to find)");
        String op = sc.nextLine();
        int maxmin = calculate(a,b, op);
        System.out.println("The max or min no is " + maxmin);

        sc.close();
    }
    
}
