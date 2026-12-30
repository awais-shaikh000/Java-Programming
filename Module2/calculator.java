package Module2;

import java.util.Scanner;

public class calculator {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 1st number");
        double num1 = sc.nextDouble();

        System.out.println("Enter 2nd number");
        double num2 = sc.nextDouble();
        sc.nextLine();

        System.out.println("Enter operation to perform");
        String operation = sc.nextLine();

        if (operation.equals("+")){
            System.out.println("Addition is " + (num1+num2));
        }else if (operation.equals("-")){
            System.out.println("Subtraction is " + (num1-num2));
        }else if(operation.equals("*")){
            System.out.println("Multiplication is " + (num1*num2));
        }else if(operation.equals("/")){
            if(num2!=0){
                System.out.println("Division is " + (num1/num2));
            }else{
                System.out.println("Invalid Division");
            }
        }else{
            System.out.println("Invalid Operation");
        }
        sc.close();
    }
    
}
