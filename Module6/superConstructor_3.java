package Module6;

// NOTE : There is no need to write super explicitely.  
//        Java automatically calls parent constructor first,however writing it is a good practice.

public class superConstructor_3{
    static class Person{

        Person(){
            System.out.println("Person constructor called");
        }
    }

    static class Student extends Person{

        Student(){
            super();
            System.out.println("Student constructor called");
            
        }
        
        void display(){
                System.out.println("exit");
        }

    }

    public static void main(String[] args) {
        Student s1 = new Student();
        s1.display();
    
    }
}
