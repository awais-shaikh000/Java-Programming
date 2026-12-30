package Module5;

public class MethodOverriding_10 {
    
    static class Shape{
        void draw(){
            System.out.println("Drawing a shape");
        }
    }

    static class Circle extends Shape{
        @Override
        void draw(){
            System.out.println("Drawing a circle");
        }
    }

    static class Rectangle extends Shape{
        @Override
        void draw(){
            System.out.println("Drawing a Rectangle");
        }
    }

    public static void main(String[] args) {

        Shape s1 = new Shape();
        s1.draw();
        
        Circle c1 = new Circle();
        c1.draw();

        Rectangle r1 = new Rectangle();
        r1.draw();
    }
}
