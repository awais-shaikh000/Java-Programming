package Module5;

class Laptop{
    String brand;
    String model;
    String processor;
    int ram;
    int storage;
    double price;

    public void display(String brand, String model, String processor, int ram, int storage, double price){
        System.out.println("Brand : "+brand);
        System.out.println("Model : "+model);
        System.out.println("Processor : "+processor);
        System.out.println("RAM : " +ram);
        System.out.println("Storage : "+storage);
        System.out.println("Price : "+price);

    }

}


public class class_1 {
    

    public static void main(String[] args){
        Laptop l1 = new Laptop();
        l1.brand = "Lenovo";
        l1.model = "Ideapad Slim 3";
        l1.processor = "Intel i3";
        l1.ram = 8;
        l1.storage = 256;
        l1.price = 38000;
        l1.display(l1.brand, l1.model, l1.processor, l1.ram, l1.storage, l1.price);

        System.out.println();

        Laptop l2 = new Laptop();
        l2.brand = "Asus";
        l2.model = "Vivobook";
        l2.processor = "Intel i3";
        l2.ram = 8;
        l2.storage = 256;
        l2.price = 27000;
        l2.display(l2.brand, l2.model, l2.processor, l2.ram, l2.storage, l2.price);
        
    }
        
}
