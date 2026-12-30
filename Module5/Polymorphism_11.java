package Module5;

public class Polymorphism_11 {
    
    static class Employee{
        void work(){
            System.out.println("Employee is working");
        }
    }

    static class Developer extends Employee{
        @Override
        void work(){
            System.out.println("Developer is writing code");
        }
    }

    static class Manager extends Employee{
        @Override
        void work(){
            System.out.println("Manager is managing the team");
        }
    }

    public static void main(String[] args) {
        
        Employee e;

        e = new Employee();
        e.work();
        
        e = new Developer();
        e.work();

        e = new Manager();
        e.work();

        // Employee e1 = new Employee();
        // e1.work();

        // Developer d1 = new Developer();
        // d1.work();

        // Manager m1 = new Manager();
        // m1.work();
    }
}
