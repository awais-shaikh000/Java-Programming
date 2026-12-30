package Module6;

public class finalVariable_4 {
    
    static class Bank{
        final String BANK_NAME = "State Bank";
        final int IFSC_code = 12345;

        void display(){
        System.out.println("Bank Name : " + BANK_NAME); 
        System.out.println("IFSC Code : " + IFSC_code); 
        }
    }

    public static void main(String[] args) {
        Bank b1 = new Bank();
        b1.display();

//      b1.BANK_NAME = "HDFC";    NOT ALLOWED
//      b1.display();

    }
    

}
