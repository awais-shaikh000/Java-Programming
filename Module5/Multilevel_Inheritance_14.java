package Module5;

public class Multilevel_Inheritance_14 {
    
    static class Vehicle{
        void fuelType(){
            System.out.println("uses Petrol");
        }
    }

    static class Car extends Vehicle{
        void start(){
            System.out.println("Car Started");
        }
    }

    static class SportsCar  extends Car{
        void turboMode(){
            System.out.println("Turbo Mode Activated");
        }
    }

    public static void main(String[] args) {
        
        SportsCar s1 = new SportsCar();
        s1.fuelType();
        s1.start();
        s1.turboMode();
    }
}
