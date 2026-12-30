package Module1;

import java.util.Scanner;
public class scanner {
    String name;
    int age;
    String city;
    double percent;

    static void display(String name , int age , String city , double percent){
        System.out.println("---- STUDENT DETAILS ----");
        System.out.println("Name : " + name);
        System.out.println("Age :" + age);
        System.out.println("City :" + city);
        System.out.println("Percentage :" + percent + "%");
     
    }
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
    
        System.out.println("Enter you name -");
        String name = sc.nextLine();

        System.out.println("Enter you age -");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter current city -");
        String city = sc.nextLine();

        System.out.println("Enter percentage obtained - ");
        double percent = sc.nextDouble();

        display(name,age,city,percent);
        sc.close();
    }
}

