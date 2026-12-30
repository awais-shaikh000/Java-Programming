package Module5;

public class Constructor_4 {

    static class Book{

        String title;
        String author;
        int price;
        int pages;
    
        Book(String t , String a , int p , int pg){
            title = t;
            author = a;
            price = p;
            pages = pg;
        }
        void display(){
            System.out.println();
            System.out.println();
            System.out.println("title : " + title);
            System.out.println("author : " + author);
            System.out.println("price : rs." + price);
            System.out.println("pages : " + pages + " pgs");
        }
    }

    public static void main(String[] args){


        Book b1 = new Book("Atomic Habits" , "James Clear" , 200 , 190);
        b1.display();

        Book b2 = new Book("NCERT" , "Government" , 800 , 550);
        b2.display();

        Book b3 = new Book("Harry potter", "J.K.Rowling", 1200, 400);
        b3.display();    
        
    }
    
}
