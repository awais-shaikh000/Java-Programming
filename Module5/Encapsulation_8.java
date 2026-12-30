package Module5;

public class Encapsulation_8 {

    static class Employee{
        private int ID;
        private String name;
        private String department;
        private int salary;

        Employee (int ID , String name , String department , int salary){
            this.ID = ID;
            this.name = name;
            this.department = department;
            this.salary = salary;
        }

        int getID(){
            return ID;
        }

        String getName(){
            return name;
        }

        String getDepartment(){
            return department;
        }

        int getSalary(){
            return salary;
        }

        void setName(String name){
            this.name = name;
        }

        void setDepartment(String department){
            this.department = department;
        }

        void setSalary(int salary){
            if (salary >=15000 && salary<=200000){
                this.salary = salary;
            }
        }

        void display(){
            System.out.println();
            System.out.println();
            System.out.println("---- Employee Details ----");
            System.out.println("Employee name : " + getName());
            System.out.println("Employee ID : " + getID());
            System.out.println("Employee Department : " + getDepartment());
            System.out.println("Employee Salary : " + getSalary());

        }

    }

    public static void main(String[] args) {

        Employee e1 = new Employee(1000 , "Rohan" , "invalid" , 0);
        e1.display();  
        e1.setDepartment("Managing");
        e1.setSalary(75000);
        e1.display();
        e1.setSalary(50000);
        e1.display();
    }  
}
