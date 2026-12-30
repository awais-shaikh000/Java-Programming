package Module3;

// Grades using return type.

import java.util.Scanner;

public class returnType_3 {

    static char calculateGrade(double percent){
        if (percent >= 90 ){
            return 'A';
        }else if(percent >= 80){
            return 'B';
        }else if(percent >= 70){
            return 'C';
        }else if(percent >= 60){
            return 'D';
        }else {
            return 'F';
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Percentage obtained");
        double percent = sc.nextDouble(); 

        char grade = calculateGrade(percent);
        System.out.println("Grade : " + grade); 

        sc.close();
    }
    
}
