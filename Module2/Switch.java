package Module2;

import java.util.Scanner;
public class Switch {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("------ AREA CALCULATOR ------");
        System.out.println("Enter 1 for area of Square");
        System.out.println("Enter 2 for area of Rectangle");
        System.out.println("Enter 3 for area of Circle");
        System.out.println("Enter 4 for area of Triangle");
        
        int num = sc.nextInt();

        switch(num){
            case 1:
                System.out.println("Enter side of Square");
                int side = sc.nextInt();
                System.out.println("Area of Square is " +(side*side));
                break;
            
            case 2:
                System.out.println("Enter length of Rectangle");
                int len = sc.nextInt();
                System.out.println("Enter breadth of Square");
                int bre = sc.nextInt();
                System.out.println("Area of Rectangle is " +(len*bre));
                break;
            
            case 3:
                System.out.println("Enter radius of Circle");
                double rad = sc.nextDouble();
                System.out.println("Area of Circle is " +(3.14*rad*rad));
                break;

            case 4:
                System.out.println("Enter height of triangle");
                double h = sc.nextDouble();
                System.out.println("Enter Base of Triangle");
                double b = sc.nextDouble();
                System.out.println("Area of Triangle is " +(0.5*b*h));
                break;
        }
        sc.close();
    }
    
}
