package Module3;
import java.util.Scanner;
//Method overloading 

public class methodeOverloading_4 {

    static void salary(int basicSalary){
        System.out.println("your basic salary :" + basicSalary); 
    }

    static void salary(int basicSalary , int overTimeHours){
        System.out.println("your basic salary incluing overtime hours :" + (basicSalary + (overTimeHours*500)));
    }

    static void salary(int basicSalary , int overTimeHours , int bonus){
        System.out.println("your basic salary incluing overtime hours and bonus :" + (basicSalary + (overTimeHours*500) + bonus));
    }

    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        int overTimeHours = 5;

        System.out.println("Enter your Basic Salary");
        int basicSalary = sc.nextInt();

        int bonus = 5000;
        salary(basicSalary);
        salary(basicSalary , overTimeHours);
        salary(basicSalary, overTimeHours, bonus);

        sc.close();
    }
    
}
