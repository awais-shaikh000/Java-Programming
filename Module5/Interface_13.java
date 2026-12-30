package Module5;

public class Interface_13 {
    
    interface SmartDevice{

        void turnOn();
        void turnOff();
    }

    static class SmartTV implements SmartDevice {

        @Override
        public void turnOn(){
            System.out.println("Smart TV turning On");
        }

        @Override
        public void turnOff(){
            System.out.println("Smart TV turning Off");
        }
    }

    static class SmartFan implements SmartDevice{

        @Override
        public void turnOn(){
            System.out.println("Smart fan turning On");
        }

        @Override
        public void turnOff(){
            System.out.println("Smart fan turning Off");
        }

    }

    public static void main(String[] args) {

        SmartTV t1 = new SmartTV();
        t1.turnOn();
        t1.turnOff();

        SmartFan f1 = new SmartFan();
        f1.turnOn();
        f1.turnOff();

    }
}
