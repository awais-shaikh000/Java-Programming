package Module3;

// Student report System.

import java.util.Scanner;
public class parameters_2 {

    static void calculateResult(String name , int phy , int chem , int maths){
        
        System.out.println("------ Report Card ------");
        System.out.println("Student Name : " +name);

        System.out.println("PHYSICS = " + phy);
        System.out.println("CHEMISTRY = " + chem);
        System.out.println("MATHS = " + maths);

        if ( phy<40 || chem<40 || maths<40 ){
            System.out.println("Grade : F");
            System.out.println("Result : Fail");               
        }else{

            double total = phy + chem + maths ;
            double percent = (total/300) * 100;
            System.out.println("Percentage :" +percent+ "%");

            if (percent>=90){
                System.out.println("Grade : A+");
                System.out.println("Result : Pass"); 
            }else if(percent>=80 && percent<=89){
                System.out.println("Grade = A");
                System.out.println("Result : Pass"); 
            }else if (percent>=70 && percent<=79){
                System.out.println("Grade = B+");
                System.out.println("Result : Pass"); 
            }else if(percent>=60 && percent<=69){
                System.out.println("Grade = B");
                System.out.println("Result : Pass"); 
            }else if(percent>=50 && percent<=59){
                System.out.println("Grade = C");
                System.out.println("Result : Pass"); 
            }else if(percent>=40 && percent<=49){
                System.out.println("Grade = D");
                System.out.println("Result : Pass"); 
            }else if(percent<40){
                System.out.println("Grade = F");
                System.out.println("Result : Fail"); 
            }
        
        }

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Student name ");
        String name = sc.nextLine();

        System.out.println("Enter Physics Marks");
        int phy = sc.nextInt();

        System.out.println("Enter Chemistry Marks");
        int chem = sc.nextInt();

        System.out.println("Enter Maths Marks");
        int maths = sc.nextInt();

        calculateResult(name, phy, chem, maths);
        sc.close();
    }   
}
