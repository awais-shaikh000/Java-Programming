package Module5;

public class static_6 {

    static class Employee{
        String name;
        int Employee_ID;
        int salary;
        static String company;

        Employee(String name , int Employee_ID , int salary ){
        this.name = name;
        this.Employee_ID = Employee_ID;
        this.salary = salary;
        }

        void display(){
            System.out.println();
            System.out.println();
            System.out.println("Employee name : "+ name);
            System.out.println("Employee ID : " + Employee_ID);
            System.out.println("Employee Salary : " + salary);
            System.out.println("Company name : " + Employee.company);
        }
    }

    public static void main(String[] args){

        Employee.company = "Coca-Cola";

        Employee e1 = new Employee("Rohan" , 1001 , 30000);
        e1.display();

        Employee e2 = new Employee("Rahul" , 1002 , 35000);
        e2.display();

        Employee e3 = new Employee("Rakesh" , 1003 , 40000);
        e3.display();

    }

    
}
