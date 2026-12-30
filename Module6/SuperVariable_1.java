package Module6;

public class SuperVariable_1 {
    static class Person{
        String city = "Mumbai";
    }

    static class Student extends Person{
        String city = "Pune"; 

        void display(){
            System.out.println(city);
            System.out.println(super.city);
        }
    }

    public static void main(String[] args){
        Student s1 = new Student();
        s1.display();

    }
}
