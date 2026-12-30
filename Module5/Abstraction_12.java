package Module5;

public class Abstraction_12 {
    
    abstract static class Appliance{
        abstract void operate();

        void powerOn(){
            System.out.println("Powering on...");
        }
    }

    static class washingMachine extends Appliance{
        @Override
        void operate(){
            System.out.println("Washing Clothes...");
        }
    }

    static class Refrigerator extends Appliance{
        @Override
        void operate(){
            System.out.println("Cooling food...");
        }
    }
    public static void main(String[] args) {
        
        washingMachine w1 = new washingMachine();
        w1.powerOn();
        w1.operate();

        Refrigerator r1 = new Refrigerator();
        r1.powerOn();
        r1.operate();
    }
}
