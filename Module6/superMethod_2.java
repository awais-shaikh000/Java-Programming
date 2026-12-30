package Module6;

public class superMethod_2 {
    
    static class Vehicle{
        void start(){
            System.out.println("Vehicle Started");
        }
    }

    static class Car extends Vehicle{
        @Override

        void start(){
            super.start();
            System.out.println("Car Started with push button");
        }
    }

    public static void main(String[] args) {
        Car c1 = new Car();
        c1.start();
    }
}
