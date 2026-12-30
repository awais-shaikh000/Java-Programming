package Module5;

public class Heirarchical_Inheritance_15 {
    
    static class Employee{
        void login(){
            System.out.println("Employee logged in");
        }
    }

    static class Developer extends Employee{
        void writeCode(){
            System.out.println("Writing code");
        }
    }

    static class Tester extends Employee{
        void testSoftware(){
            System.out.println("Testing Software");
        }
    }

    public static void main(String[] args) {
        
        Developer d1 = new Developer();
        d1.login();
        d1.writeCode();

        Tester t1 = new Tester();
        t1.login();
        t1.testSoftware();
        
    }
}
