package Module5;

public class Constructor_5 {

    static class Mobile{
        String brand;
        String model;
        int storage;
        int price;

        Mobile(String brand , String model , int storage , int price){
            this.brand = brand;
            this.model = model;
            this.storage = storage;
            this.price = price;
        }
        void display(){
            System.out.println();
            System.out.println();
            System.out.println("Brand : " + brand);
            System.out.println("Model : " + model);
            System.out.println("Storage : " + storage);
            System.out.println("Price : " + price);
        }


    }

    public static void main(String[] args){

        Mobile m1 = new Mobile("Redmi" , "note 7 pro" , 64 , 15000);
        m1.display();

        Mobile m2 = new Mobile("Motorola" , "G73" , 128 , 19000);
        m2.display();

        Mobile m3 = new Mobile ("Oppo" , "K12x" , 128 , 12000);
        m3.display();
    }
    
}
