package Module5;

public class Inheritance_9 {
    
    static class Person{
        String name;
        int age;

        void displayPerson(){
            System.out.println("Name : " + name);
            System.out.println("Age : " + age);
        }
    }

    static class Employee extends Person{
        int Employee_ID;
        int salary;
        
        void displayEmployee(){
            System.out.println("Employee ID : " +Employee_ID);
            System.out.println("Employee Salary : " + salary);

        }
    }

    public static void main(String[] args){

        Employee e1 = new Employee();
        e1.name = "Rohan";
        e1.age = 40;
        e1.Employee_ID = 1001;
        e1.salary = 35000;
        e1.displayPerson();
        e1.displayEmployee();

    }

}
