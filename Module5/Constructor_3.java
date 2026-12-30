package Module5;

public class Constructor_3 {

    static class Employee {
        String name;
        int Employee_ID;
        String Department;
        int salary;

        Employee (){
            name = "unknown";
            Employee_ID = 0;
            Department = "Not Assigned";
            salary = 0;
        }
        
        void display(){
            System.out.println();
            System.out.println();
            System.out.println("----- Employee Details -----");
            System.out.println("Name : " + name);
            System.out.println("Employee ID : " + Employee_ID);
            System.out.println("Department : " + Department);
            System.out.println("Salary : " + salary);
        }

    }

    public static void main(String[] args){
        
        Employee e0 = new Employee();
        e0.display();

        Employee e1 = new Employee();
        e1.name = "abc";
        e1.Employee_ID = 123;
        e1.Department = "Managing";
        e1.salary = 80000;
        e1.display();

        Employee e2 = new Employee();
        e2.name = "xyz";
        e2.Employee_ID = 8910;
        e2.Department = "Sales";
        e2.salary = 70000;
        e2.display();

        Employee e3 = new Employee();
        e3.name = "pqr";
        e3.Employee_ID = 456;
        e3.Department = "HR";
        e3.salary = 60000;
        e3.display();

    }
}
