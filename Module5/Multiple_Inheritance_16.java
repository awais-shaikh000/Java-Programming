package Module5;

public class Multiple_Inheritance_16 {
    
    interface Printer{
        void print();
    }

    interface Scanner{
        void scan();
    }

    static class AllInOnePrinter implements Printer , Scanner{

        @Override
        public void print(){
            System.out.println("Printing Document");
        }

        @Override
        public void scan(){
            System.out.println("Scanning Document");
        }
    }

    public static void main(String[] args) {
        
        AllInOnePrinter a1 = new AllInOnePrinter();
        a1.print();
        a1.scan();

    }
}


