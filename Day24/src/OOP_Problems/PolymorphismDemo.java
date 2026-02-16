package OOP_Problems;
class Shape {
    void draw() {
        System.out.println("Drawing a shape");
    }
}

class Circle extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing Circle");
    }
}

class Rectangle extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing Rectangle");
    }
}

public class PolymorphismDemo {
    public static void main(String[] args) {

        Shape s1 = new Circle();      // parent reference
        Shape s2 = new Rectangle();

        s1.draw();   // Calls Circle's draw()
        s2.draw();   // Calls Rectangle's draw()
    }
}
