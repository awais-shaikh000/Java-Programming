package Module5;
/*🎯 Challenge

Create a class named Student with the following fields:

Name
Roll Number
Age
Branch
CGPA

In main():

Create three different Student objects.
Assign different values to each object.
Print the details of all three students in a neat format.
 */


public class class_2 {

    static class Student{
        String name;
        int rollNo;
        int age;
        String branch;
        double percent;

        void display(){
            System.out.println();
            System.out.println();
            System.out.println("----- Student details-----");
            System.out.println("Name : " + name);
            System.out.println("roll number : " + rollNo);
            System.out.println("Age : " + age);
            System.out.println("Branch : " + branch);
            System.out.println("Percentage : " + percent);
        }
    }

    public static void main(String[] args){
        
        Student s1 = new Student();
        s1.name = "Zainab";
        s1.rollNo = 15;
        s1.age = 15;
        s1.branch = "School";
        s1.percent = 35;
        s1.display();

        Student s2 = new Student();
        s2.name = "abc";
        s2.rollNo = 19;
        s2.age = 17;
        s2.branch = "college";
        s2.percent = 45;    
        s2.display();

        Student s3 = new Student();
        s3.name = "Xyz";
        s3.rollNo = 78;
        s3.age = 19;
        s3.branch = "COMPS";
        s3.percent = 75;
        s3.display();

    } 
}
