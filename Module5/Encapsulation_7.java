package Module5;

public class Encapsulation_7 {

    static class bankAccount{
        private int accountNo;
        private String name;
        private int balance;

        bankAccount(int accountNo , String name , int balance){
            this.accountNo = accountNo;
            this.name = name;
            this.balance = balance;

        }
    
        String getName(){
            return name;
        }

        int getbalance(){
            return balance;
        }

        int getaccountNo(){
            return accountNo;
        }


        void setName(String name){
            this.name = name;
        }

        void setBalance(int balance){
            if(balance>=0){
                this.balance = balance;
            }
        }

        void setaccountNo(int accountNo){
            this.accountNo = accountNo;
        }
    }

    public static void main(String[] args) {


        
        bankAccount b1 = new bankAccount( 1001 , "Qwerty" , 00);

        b1.setName("Rohan");
        b1.setBalance(50000);
        b1.setaccountNo(12345);

        System.out.println("Account holder name : " + b1.getName());
        System.out.println("Account number : " + b1.getaccountNo());
        System.out.println("Account holder balance : " + b1.getbalance());
        
        
    }

    
    
}
